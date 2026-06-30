import zlib
import struct
import os

def write_png(buf, width, height, filepath):
    # PNG signature
    png = bytearray([137, 80, 78, 71, 13, 10, 26, 10])
    
    # IHDR chunk: color_type = 6 (RGBA)
    ihdr_data = struct.pack('>IIBBBBB', width, height, 8, 6, 0, 0, 0)
    png += struct.pack('>I', 13) + b'IHDR' + ihdr_data + struct.pack('>I', zlib.crc32(b'IHDR' + ihdr_data))
    
    # IDAT chunk
    raw_data = bytearray()
    for y in range(height):
        raw_data.append(0)  # Filter type 0
        for x in range(width):
            r, g, b, a = buf[y * width + x]
            raw_data.extend([r, g, b, a])
            
    compressed = zlib.compress(raw_data)
    png += struct.pack('>I', len(compressed)) + b'IDAT' + compressed + struct.pack('>I', zlib.crc32(b'IDAT' + compressed))
    
    # IEND chunk
    png += struct.pack('>I', 0) + b'IEND' + struct.pack('>I', zlib.crc32(b'IEND'))
    
    os.makedirs(os.path.dirname(filepath), exist_ok=True)
    with open(filepath, 'wb') as f:
        f.write(png)
    print(f"Generated RGBA texture: {filepath}")

def generate_textures():
    w, h = 32, 32
    
    # 1. Town Hall Bottom: Tiled Dark Stone Platform
    bottom_buf = []
    for y in range(h):
        for x in range(w):
            # Heavy 3D border shading
            if x < 2 or y < 2 or x >= w - 2 or y >= h - 2:
                col = (45, 45, 48, 255) # Dark shadow border
            elif x == 2 or y == 2 or x == w - 3 or y == h - 3:
                col = (115, 115, 120, 255) # Lighter inner bevel highlight
            else:
                # Stone noise/tiles
                is_tile_mortar = (x % 10 == 0 or y % 10 == 0)
                if is_tile_mortar:
                    col = (55, 55, 58, 255)
                else:
                    val = 80 + ((x * 7 + y * 13) % 15)
                    col = (val, val, val + 5, 255)
            bottom_buf.append(col)
    write_png(bottom_buf, w, h, "src/main/resources/assets/examplemod/textures/block/town_hall_bottom.png")

    # 2. Town Hall Side: Polished Wood Paneling with Riveted Steel corner brackets
    side_buf = []
    for y in range(h):
        for x in range(w):
            if x < 4 or x >= w - 4:
                # Steel Corner Braces
                is_brace_edge = (x == 3 or x == w - 4)
                is_rivet = (y % 6 == 2 and (x == 1 or x == w - 2))
                if is_brace_edge:
                    col = (80, 80, 85, 255)  # Dark brace border shadow
                elif is_rivet:
                    col = (210, 210, 220, 255) # Glowing silver rivets
                else:
                    col = (140, 140, 150, 255) # Steel backing plate
            else:
                # Wood panel center: Polish dark oak grain
                is_plank_gap = (y % 8 == 0)
                if is_plank_gap:
                    col = (75, 45, 25, 255)  # Dark shadow gap
                else:
                    # Alternating wood grain lines
                    wood_val = 110 - ((y * 11 + x * 5) % 15)
                    col = (wood_val + 10, wood_val - 25, wood_val - 50, 255)
            side_buf.append(col)
    write_png(side_buf, w, h, "src/main/resources/assets/examplemod/textures/block/town_hall_side.png")

    # 3. Town Hall Top: Runic Console set inside a detailed highlighted Brass Bezel
    top_buf = []
    for y in range(h):
        for x in range(w):
            # 1. Outer Brass Bezel (rich yellow-gold)
            if x < 4 or y < 4 or x >= w - 4 or y >= h - 4:
                is_bezel_highlight = (x == 1 or y == 1 or x == w - 2 or y == h - 2)
                is_bezel_shadow = (x == 0 or y == 0 or x == w - 1 or y == h - 1 or x == 3 or y == 3 or x == w - 4 or y == h - 4)
                if is_bezel_highlight:
                    col = (230, 195, 80, 255)  # Gold/brass highlights
                elif is_bezel_shadow:
                    col = (130, 100, 30, 255)   # Brass shadows
                else:
                    col = (195, 155, 50, 255)   # Base warm brass
                    
            # 2. Central Terminal Screen
            else:
                # Active Status LED indicators at corners
                if (x == 5 and y == 5):
                    col = (0, 255, 0, 255) # Green status LED
                elif (x == 26 and y == 5):
                    col = (255, 0, 0, 255) # Red status LED
                else:
                    # Glowing cyan circular circuit display
                    dist_to_center_sq = (x - 15.5)**2 + (y - 15.5)**2
                    # Draw concentric circle rings (around radius 6 and 9)
                    is_cyan_ring = (30 < dist_to_center_sq < 42) or (75 < dist_to_center_sq < 90)
                    is_cyan_cross = (is_cyan_ring and (x == 15 or x == 16 or y == 15 or y == 16))
                    
                    if is_cyan_ring or is_cyan_cross:
                        col = (0, 240, 245, 255)  # Active Cyan Screen Rune
                    else:
                        # Dark screen glass backing with subtle CRT scan lines
                        screen_val = 30 + (y % 3) * 5
                        col = (screen_val - 5, screen_val, screen_val + 5, 255)
                        
            top_buf.append(col)
    write_png(top_buf, w, h, "src/main/resources/assets/examplemod/textures/block/town_hall_top.png")

if __name__ == '__main__':
    generate_textures()
