package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;
public abstract class wgf {
    public static final nte a(cue cueVar) {
        long j;
        try {
            nmc d = cueVar.d();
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
                                                cueVar.h((byte) 96);
                                                String str = new String(cueVar.j(), StandardCharsets.UTF_8);
                                                b(b, str.length());
                                                return new cte(str);
                                            }
                                            throw new IOException("Unidentifiable major type: " + ((b2 >> 5) & 7));
                                        }
                                        cueVar.h((byte) 64);
                                        byte[] j2 = cueVar.j();
                                        int length = j2.length;
                                        b(b, length);
                                        return new yre(loe.o(length, j2));
                                    }
                                    long b3 = cueVar.b();
                                    if (b3 > 0) {
                                        j = b3;
                                    } else {
                                        j = ~b3;
                                    }
                                    b(b, j);
                                    return new pse(b3);
                                }
                                return new xre(cueVar.e());
                            }
                            throw new IOException("Tags are currently unsupported");
                        }
                        long c = cueVar.c();
                        if (c <= 1000) {
                            b(b, c);
                            int i2 = (int) c;
                            vec[] vecVarArr = new vec[i2];
                            nte nteVar = null;
                            int i3 = 0;
                            while (i3 < c) {
                                nte a = a(cueVar);
                                if (nteVar != null && a.compareTo(nteVar) <= 0) {
                                    throw new IOException("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + nteVar.toString() + "\nCurrent key: " + a.toString());
                                }
                                vecVarArr[i3] = new vec(a, a(cueVar), false, (byte) 17);
                                i3++;
                                nteVar = a;
                            }
                            TreeMap treeMap = new TreeMap();
                            while (i < i2) {
                                vec vecVar = vecVarArr[i];
                                if (!treeMap.containsKey((nte) vecVar.b)) {
                                    treeMap.put((nte) vecVar.b, (nte) vecVar.c);
                                    i++;
                                } else {
                                    throw new IOException("Attempted to add duplicate key to canonical CBOR Map.");
                                }
                            }
                            return new yse(kxd.c(treeMap));
                        }
                        throw new IOException("Parser being asked to read a large CBOR map");
                    }
                    long a2 = cueVar.a();
                    if (a2 <= 1000) {
                        b(b, a2);
                        nte[] nteVarArr = new nte[(int) a2];
                        while (i < a2) {
                            nteVarArr[i] = a(cueVar);
                            i++;
                        }
                        return new sre(tvd.B(nteVarArr));
                    }
                    throw new IOException("Parser being asked to read a large CBOR array");
                } catch (IOException | RuntimeException e) {
                    throw new kse(e);
                }
            }
            throw new IOException("Parser being asked to parse an empty input stream");
        } catch (IOException e2) {
            throw new kse(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j >= 24) {
                    return;
                }
                throw new IOException(js8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
            case 25:
                if (j < 256) {
                    throw new IOException(js8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new IOException(js8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new IOException(js8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
