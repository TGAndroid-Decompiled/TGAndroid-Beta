package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;
public abstract class xdf {
    public static final zqe a(ore oreVar) {
        long j;
        try {
            wjc d = oreVar.d();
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
                                                oreVar.h((byte) 96);
                                                String str = new String(oreVar.j(), StandardCharsets.UTF_8);
                                                b(b, str.length());
                                                return new oqe(str);
                                            }
                                            throw new IOException("Unidentifiable major type: " + ((b2 >> 5) & 7));
                                        }
                                        oreVar.h((byte) 64);
                                        byte[] j2 = oreVar.j();
                                        int length = j2.length;
                                        b(b, length);
                                        return new kpe(xle.o(length, j2));
                                    }
                                    long b3 = oreVar.b();
                                    if (b3 > 0) {
                                        j = b3;
                                    } else {
                                        j = ~b3;
                                    }
                                    b(b, j);
                                    return new bqe(b3);
                                }
                                return new jpe(oreVar.e());
                            }
                            throw new IOException("Tags are currently unsupported");
                        }
                        long c = oreVar.c();
                        if (c <= 1000) {
                            b(b, c);
                            int i2 = (int) c;
                            pib[] pibVarArr = new pib[i2];
                            zqe zqeVar = null;
                            int i3 = 0;
                            while (i3 < c) {
                                zqe a = a(oreVar);
                                if (zqeVar != null && a.compareTo(zqeVar) <= 0) {
                                    throw new IOException("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + zqeVar.toString() + "\nCurrent key: " + a.toString());
                                }
                                pibVarArr[i3] = new pib(a, a(oreVar), false, (byte) 19);
                                i3++;
                                zqeVar = a;
                            }
                            TreeMap treeMap = new TreeMap();
                            while (i < i2) {
                                pib pibVar = pibVarArr[i];
                                if (!treeMap.containsKey((zqe) pibVar.b)) {
                                    treeMap.put((zqe) pibVar.b, (zqe) pibVar.c);
                                    i++;
                                } else {
                                    throw new IOException("Attempted to add duplicate key to canonical CBOR Map.");
                                }
                            }
                            return new kqe(wud.c(treeMap));
                        }
                        throw new IOException("Parser being asked to read a large CBOR map");
                    }
                    long a2 = oreVar.a();
                    if (a2 <= 1000) {
                        b(b, a2);
                        zqe[] zqeVarArr = new zqe[(int) a2];
                        while (i < a2) {
                            zqeVarArr[i] = a(oreVar);
                            i++;
                        }
                        return new epe(gtd.B(zqeVarArr));
                    }
                    throw new IOException("Parser being asked to read a large CBOR array");
                } catch (IOException | RuntimeException e) {
                    throw new wpe(e);
                }
            }
            throw new IOException("Parser being asked to parse an empty input stream");
        } catch (IOException e2) {
            throw new wpe(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j >= 24) {
                    return;
                }
                throw new IOException(np8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
            case 25:
                if (j < 256) {
                    throw new IOException(np8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new IOException(np8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new IOException(np8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
