package com.googlecode.mp4parser.h264.read;

import com.googlecode.mp4parser.h264.CharCache;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes16.dex */
public class BitstreamReader {
    protected static int bitsRead;
    private int curByte;
    protected CharCache debugBits = new CharCache(50);

    /* JADX INFO: renamed from: is */
    private InputStream f139is;
    int nBit;
    private int nextByte;

    public BitstreamReader(InputStream is) throws IOException {
        this.f139is = is;
        this.curByte = is.read();
        this.nextByte = is.read();
    }

    public boolean readBool() throws IOException {
        return read1Bit() == 1;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    public int read1Bit() throws IOException {
        char c;
        int res = -1;
        if (this.nBit == 8) {
            advance();
            if (this.curByte != -1) {
                res = (this.curByte >> (7 - this.nBit)) & 1;
                this.nBit++;
                CharCache charCache = this.debugBits;
                if (res == 0) {
                    c = '0';
                } else {
                    c = '1';
                }
                charCache.append(c);
                bitsRead++;
            }
        } else {
            res = (this.curByte >> (7 - this.nBit)) & 1;
            this.nBit++;
            CharCache charCache2 = this.debugBits;
            if (res == 0) {
                c = '0';
            } else {
                c = '1';
            }
            charCache2.append(c);
            bitsRead++;
        }
        return res;
    }

    public long readNBit(int n) throws IOException {
        if (n > 64) {
            throw new IllegalArgumentException("Can not readByte more then 64 bit");
        }
        long val = 0;
        for (int i = 0; i < n; i++) {
            val = (val << 1) | ((long) read1Bit());
        }
        return val;
    }

    private void advance() throws IOException {
        this.curByte = this.nextByte;
        this.nextByte = this.f139is.read();
        this.nBit = 0;
    }

    public int readByte() throws IOException {
        if (this.nBit > 0) {
            advance();
        }
        int res = this.curByte;
        advance();
        return res;
    }

    public boolean moreRBSPData() throws IOException {
        if (this.nBit == 8) {
            advance();
        }
        int tail = 1 << ((8 - this.nBit) - 1);
        int mask = (tail << 1) - 1;
        boolean hasTail = (this.curByte & mask) == tail;
        return (this.curByte == -1 || (this.nextByte == -1 && hasTail)) ? false : true;
    }

    public long getBitPosition() {
        return (bitsRead * 8) + (this.nBit % 8);
    }

    public long readRemainingByte() throws IOException {
        return readNBit(8 - this.nBit);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:17:0x002d A[LOOP:2: B:16:0x002b->B:17:0x002d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:18:0x0035 A[LOOP:0: B:12:0x0024->B:18:0x0035, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0044 A[LOOP:1: B:14:0x0027->B:19:0x0044, LOOP_END] */
    public int peakNextBits(int n) throws IOException {
        int[] bits;
        int i;
        int cnt;
        int i2;
        int i3;
        int result = -1;
        if (n > 8) {
            throw new IllegalArgumentException("N should be less then 8");
        }
        if (this.nBit == 8) {
            advance();
            if (this.curByte != -1) {
                bits = new int[16 - this.nBit];
                i = this.nBit;
                cnt = 0;
                while (i < 8) {
                    bits[cnt] = (this.curByte >> (7 - i)) & 1;
                    i++;
                    cnt++;
                }
                i2 = 0;
                while (i2 < 8) {
                    bits[cnt] = (this.nextByte >> (7 - i2)) & 1;
                    i2++;
                    cnt++;
                }
                result = 0;
                for (i3 = 0; i3 < n; i3++) {
                    result = (result << 1) | bits[i3];
                }
            }
        } else {
            bits = new int[16 - this.nBit];
            i = this.nBit;
            cnt = 0;
            while (i < 8) {
                bits[cnt] = (this.curByte >> (7 - i)) & 1;
                i++;
                cnt++;
            }
            i2 = 0;
            while (i2 < 8) {
                bits[cnt] = (this.nextByte >> (7 - i2)) & 1;
                i2++;
                cnt++;
            }
            result = 0;
            while (i3 < n) {
                result = (result << 1) | bits[i3];
            }
        }
        return result;
    }

    public boolean isByteAligned() {
        return this.nBit % 8 == 0;
    }

    public void close() throws IOException {
    }

    public int getCurBit() {
        return this.nBit;
    }
}
