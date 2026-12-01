package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;
public abstract class xcf {
    public static final aqe a(pqe pqeVar) {
        long j;
        try {
            ajc d = pqeVar.d();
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
                                                pqeVar.h((byte) 96);
                                                String str = new String(pqeVar.j(), StandardCharsets.UTF_8);
                                                b(b, str.length());
                                                return new ppe(str);
                                            }
                                            throw new IOException("Unidentifiable major type: " + ((b2 >> 5) & 7));
                                        }
                                        pqeVar.h((byte) 64);
                                        byte[] j2 = pqeVar.j();
                                        int length = j2.length;
                                        b(b, length);
                                        return new loe(yke.o(length, j2));
                                    }
                                    long b3 = pqeVar.b();
                                    if (b3 > 0) {
                                        j = b3;
                                    } else {
                                        j = ~b3;
                                    }
                                    b(b, j);
                                    return new cpe(b3);
                                }
                                return new koe(pqeVar.e());
                            }
                            throw new IOException("Tags are currently unsupported");
                        }
                        long c = pqeVar.c();
                        if (c <= 1000) {
                            b(b, c);
                            int i2 = (int) c;
                            pob[] pobVarArr = new pob[i2];
                            aqe aqeVar = null;
                            int i3 = 0;
                            while (i3 < c) {
                                aqe a = a(pqeVar);
                                if (aqeVar != null && a.compareTo(aqeVar) <= 0) {
                                    throw new IOException("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + aqeVar.toString() + "\nCurrent key: " + a.toString());
                                }
                                pobVarArr[i3] = new pob(a, a(pqeVar), false, (byte) 17);
                                i3++;
                                aqeVar = a;
                            }
                            TreeMap treeMap = new TreeMap();
                            while (i < i2) {
                                pob pobVar = pobVarArr[i];
                                if (!treeMap.containsKey((aqe) pobVar.b)) {
                                    treeMap.put((aqe) pobVar.b, (aqe) pobVar.c);
                                    i++;
                                } else {
                                    throw new IOException("Attempted to add duplicate key to canonical CBOR Map.");
                                }
                            }
                            return new lpe(xtd.c(treeMap));
                        }
                        throw new IOException("Parser being asked to read a large CBOR map");
                    }
                    long a2 = pqeVar.a();
                    if (a2 <= 1000) {
                        b(b, a2);
                        aqe[] aqeVarArr = new aqe[(int) a2];
                        while (i < a2) {
                            aqeVarArr[i] = a(pqeVar);
                            i++;
                        }
                        return new foe(gsd.B(aqeVarArr));
                    }
                    throw new IOException("Parser being asked to read a large CBOR array");
                } catch (IOException | RuntimeException e) {
                    throw new xoe(e);
                }
            }
            throw new IOException("Parser being asked to parse an empty input stream");
        } catch (IOException e2) {
            throw new xoe(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j >= 24) {
                    return;
                }
                throw new IOException(yo8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
            case 25:
                if (j < 256) {
                    throw new IOException(yo8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new IOException(yo8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new IOException(yo8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
