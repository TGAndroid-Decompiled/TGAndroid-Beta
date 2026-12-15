package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;
public abstract class wif {
    public static final mve a(bwe bweVar) {
        long j;
        try {
            joc d = bweVar.d();
            if (d != null) {
                try {
                    byte b = d.b;
                    byte b2 = d.a;
                    int i = 0;
                    if (b2 != Byte.MIN_VALUE) {
                        if (b2 != -96) {
                            if (b2 != -64) {
                                if (b2 != -32) {
                                    if (b2 != 0 && b2 != 32) {
                                        if (b2 != 64) {
                                            if (b2 == 96) {
                                                bweVar.h((byte) 96);
                                                String str = new String(bweVar.j(), StandardCharsets.UTF_8);
                                                b(b, str.length());
                                                return new bve(str);
                                            }
                                            throw new IOException("Unidentifiable major type: " + ((b2 >> 5) & 7));
                                        }
                                        bweVar.h((byte) 64);
                                        byte[] j2 = bweVar.j();
                                        int length = j2.length;
                                        b(b, length);
                                        return new xte(kqe.o(length, j2));
                                    }
                                    long b3 = bweVar.b();
                                    if (b3 > 0) {
                                        j = b3;
                                    } else {
                                        j = ~b3;
                                    }
                                    b(b, j);
                                    return new oue(b3);
                                }
                                return new wte(bweVar.e());
                            }
                            throw new IOException("Tags are currently unsupported");
                        }
                        long c = bweVar.c();
                        if (c <= 1000) {
                            b(b, c);
                            int i2 = (int) c;
                            ugc[] ugcVarArr = new ugc[i2];
                            mve mveVar = null;
                            int i3 = 0;
                            while (i3 < c) {
                                mve a = a(bweVar);
                                if (mveVar != null && a.compareTo(mveVar) <= 0) {
                                    throw new IOException("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + mveVar.toString() + "\nCurrent key: " + a.toString());
                                }
                                ugcVarArr[i3] = new ugc(a, a(bweVar), false, (byte) 17);
                                i3++;
                                mveVar = a;
                            }
                            TreeMap treeMap = new TreeMap();
                            while (i < i2) {
                                ugc ugcVar = ugcVarArr[i];
                                if (!treeMap.containsKey((mve) ugcVar.b)) {
                                    treeMap.put((mve) ugcVar.b, (mve) ugcVar.c);
                                    i++;
                                } else {
                                    throw new IOException("Attempted to add duplicate key to canonical CBOR Map.");
                                }
                            }
                            return new xue(jzd.c(treeMap));
                        }
                        throw new IOException("Parser being asked to read a large CBOR map");
                    }
                    long a2 = bweVar.a();
                    if (a2 <= 1000) {
                        b(b, a2);
                        mve[] mveVarArr = new mve[(int) a2];
                        while (i < a2) {
                            mveVarArr[i] = a(bweVar);
                            i++;
                        }
                        return new rte(sxd.B(mveVarArr));
                    }
                    throw new IOException("Parser being asked to read a large CBOR array");
                } catch (IOException | RuntimeException e) {
                    throw new jue(e);
                }
            }
            throw new IOException("Parser being asked to parse an empty input stream");
        } catch (IOException e2) {
            throw new jue(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j >= 24) {
                    return;
                }
                throw new IOException(ft8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
            case 25:
                if (j < 256) {
                    throw new IOException(ft8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new IOException(ft8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new IOException(ft8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
