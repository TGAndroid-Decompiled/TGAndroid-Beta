package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;
public abstract class ydf {
    public static final are a(pre preVar) {
        long j;
        try {
            xjc d = preVar.d();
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
                                                preVar.h((byte) 96);
                                                String str = new String(preVar.j(), StandardCharsets.UTF_8);
                                                b(b, str.length());
                                                return new pqe(str);
                                            }
                                            throw new IOException("Unidentifiable major type: " + ((b2 >> 5) & 7));
                                        }
                                        preVar.h((byte) 64);
                                        byte[] j2 = preVar.j();
                                        int length = j2.length;
                                        b(b, length);
                                        return new lpe(yle.o(length, j2));
                                    }
                                    long b3 = preVar.b();
                                    if (b3 > 0) {
                                        j = b3;
                                    } else {
                                        j = ~b3;
                                    }
                                    b(b, j);
                                    return new cqe(b3);
                                }
                                return new kpe(preVar.e());
                            }
                            throw new IOException("Tags are currently unsupported");
                        }
                        long c = preVar.c();
                        if (c <= 1000) {
                            b(b, c);
                            int i2 = (int) c;
                            qib[] qibVarArr = new qib[i2];
                            are areVar = null;
                            int i3 = 0;
                            while (i3 < c) {
                                are a = a(preVar);
                                if (areVar != null && a.compareTo(areVar) <= 0) {
                                    throw new IOException("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + areVar.toString() + "\nCurrent key: " + a.toString());
                                }
                                qibVarArr[i3] = new qib(a, a(preVar), false, (byte) 19);
                                i3++;
                                areVar = a;
                            }
                            TreeMap treeMap = new TreeMap();
                            while (i < i2) {
                                qib qibVar = qibVarArr[i];
                                if (!treeMap.containsKey((are) qibVar.b)) {
                                    treeMap.put((are) qibVar.b, (are) qibVar.c);
                                    i++;
                                } else {
                                    throw new IOException("Attempted to add duplicate key to canonical CBOR Map.");
                                }
                            }
                            return new lqe(xud.c(treeMap));
                        }
                        throw new IOException("Parser being asked to read a large CBOR map");
                    }
                    long a2 = preVar.a();
                    if (a2 <= 1000) {
                        b(b, a2);
                        are[] areVarArr = new are[(int) a2];
                        while (i < a2) {
                            areVarArr[i] = a(preVar);
                            i++;
                        }
                        return new fpe(htd.B(areVarArr));
                    }
                    throw new IOException("Parser being asked to read a large CBOR array");
                } catch (IOException | RuntimeException e) {
                    throw new xpe(e);
                }
            }
            throw new IOException("Parser being asked to parse an empty input stream");
        } catch (IOException e2) {
            throw new xpe(e2);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j >= 24) {
                    return;
                }
                throw new IOException(op8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
            case 25:
                if (j < 256) {
                    throw new IOException(op8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new IOException(op8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new IOException(op8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
