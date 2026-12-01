package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;
public abstract class ycf {
    public static final bqe a(qqe qqeVar) {
        long j;
        try {
            djc d = qqeVar.d();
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
                                                qqeVar.h((byte) 96);
                                                String str = new String(qqeVar.j(), StandardCharsets.UTF_8);
                                                b(b, str.length());
                                                return new qpe(str);
                                            }
                                            throw new IOException("Unidentifiable major type: " + ((b2 >> 5) & 7));
                                        }
                                        qqeVar.h((byte) 64);
                                        byte[] j2 = qqeVar.j();
                                        int length = j2.length;
                                        b(b, length);
                                        return new moe(zke.o(length, j2));
                                    }
                                    long b3 = qqeVar.b();
                                    if (b3 > 0) {
                                        j = b3;
                                    } else {
                                        j = ~b3;
                                    }
                                    b(b, j);
                                    return new dpe(b3);
                                }
                                return new loe(qqeVar.e());
                            }
                            throw new IOException("Tags are currently unsupported");
                        }
                        long c = qqeVar.c();
                        if (c <= 1000) {
                            b(b, c);
                            int i2 = (int) c;
                            qob[] qobVarArr = new qob[i2];
                            bqe bqeVar = null;
                            int i3 = 0;
                            while (i3 < c) {
                                bqe a = a(qqeVar);
                                if (bqeVar != null && a.compareTo(bqeVar) <= 0) {
                                    throw new IOException("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + bqeVar.toString() + "\nCurrent key: " + a.toString());
                                }
                                qobVarArr[i3] = new qob(a, a(qqeVar), false, (byte) 17);
                                i3++;
                                bqeVar = a;
                            }
                            TreeMap treeMap = new TreeMap();
                            while (i < i2) {
                                qob qobVar = qobVarArr[i];
                                if (!treeMap.containsKey((bqe) qobVar.b)) {
                                    treeMap.put((bqe) qobVar.b, (bqe) qobVar.c);
                                    i++;
                                } else {
                                    throw new IOException("Attempted to add duplicate key to canonical CBOR Map.");
                                }
                            }
                            return new mpe(ytd.c(treeMap));
                        }
                        throw new IOException("Parser being asked to read a large CBOR map");
                    }
                    long a2 = qqeVar.a();
                    if (a2 <= 1000) {
                        b(b, a2);
                        bqe[] bqeVarArr = new bqe[(int) a2];
                        while (i < a2) {
                            bqeVarArr[i] = a(qqeVar);
                            i++;
                        }
                        return new goe(hsd.B(bqeVarArr));
                    }
                    throw new IOException("Parser being asked to read a large CBOR array");
                } catch (IOException | RuntimeException e) {
                    throw new yoe(e);
                }
            }
            throw new IOException("Parser being asked to parse an empty input stream");
        } catch (IOException e2) {
            throw new yoe(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j >= 24) {
                    return;
                }
                throw new IOException(zo8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
            case 25:
                if (j < 256) {
                    throw new IOException(zo8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new IOException(zo8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new IOException(zo8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
