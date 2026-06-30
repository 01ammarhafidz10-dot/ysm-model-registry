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

def generate_gui():
    w, h = 256, 256
    buf = []
    
    # Coordinates of the open book on the 256x256 canvas:
    # Book covers: X from 8 to 248, Y from 20 to 200 (width 240 pixels)
    # Left page: X from 18 to 122 (width 104 pixels)
    # Right page: X from 134 to 238 (width 104 pixels)
    
    for y in range(h):
        for x in range(w):
            # Default state: Fully Transparent
            col = (0, 0, 0, 0)
            
            # Left page tabs (X from 0 to 8)
            if 0 <= x < 8 and 30 <= y < 190:
                if 35 <= y < 55:
                    col = (180, 40, 40, 255)      # Red Tab (Home)
                elif 65 <= y < 85:
                    col = (200, 160, 40, 255)     # Gold Tab (Upgrades)
                elif 95 <= y < 115:
                    col = (110, 45, 140, 255)     # Purple Tab (Permissions)
                    
            # Book structure
            elif 8 <= x < 248 and 20 <= y < 200:
                # Page divider lines & borders
                is_outer_border = (x == 8 or x == 247 or y == 20 or y == 199)
                is_inner_border = (x == 9 or x == 246 or y == 21 or y == 198)
                is_center_binding = (x == 127 or x == 128)
                
                if is_outer_border:
                    col = (65, 40, 25, 255)  # Leather cover dark brown
                elif is_inner_border:
                    col = (90, 55, 35, 255)  # Leather cover lighter highlights
                elif is_center_binding:
                    col = (50, 30, 20, 255)  # Deep dark binding line
                else:
                    # Margins and Page backing
                    is_left_page = (14 <= x < 124)
                    is_right_page = (132 <= x < 242)
                    
                    if is_left_page or is_right_page:
                        # Parchment background color
                        base_r, base_g, base_b = 232, 217, 196
                        # Subtle noise/aging on parchment
                        noise = ((x * 19 + y * 7) % 8) - 4
                        col = (base_r + noise, base_g + noise, base_b + noise, 255)
                    else:
                        # Margin gap between cover and page edges
                        col = (75, 45, 30, 255)
            
            buf.append(col)
            
    write_png(buf, w, h, "src/main/resources/assets/examplemod/textures/gui/town_hall_gui.png")

if __name__ == '__main__':
    generate_gui()
