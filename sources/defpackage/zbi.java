package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;
public abstract class zbi {
    public static final nlh a(cmh cmhVar) {
        long j;
        try {
            edf e = cmhVar.e();
            if (e != null) {
                try {
                    byte b = e.b;
                    byte b2 = e.a;
                    int i = 0;
                    if (b2 != Byte.MIN_VALUE) {
                        if (b2 != -96) {
                            if (b2 != -64) {
                                if (b2 != -32) {
                                    if (b2 != 0 && b2 != 32) {
                                        if (b2 != 64) {
                                            if (b2 == 96) {
                                                cmhVar.l((byte) 96);
                                                String str = new String(cmhVar.n(), StandardCharsets.UTF_8);
                                                b(b, str.length());
                                                return new clh(str);
                                            }
                                            throw new IOException("Unidentifiable major type: " + ((b2 >> 5) & 7));
                                        }
                                        cmhVar.l((byte) 64);
                                        byte[] n = cmhVar.n();
                                        int length = n.length;
                                        b(b, length);
                                        return new yjh(lgh.o(length, n));
                                    }
                                    long b3 = cmhVar.b();
                                    if (b3 > 0) {
                                        j = b3;
                                    } else {
                                        j = ~b3;
                                    }
                                    b(b, j);
                                    return new pkh(b3);
                                }
                                return new xjh(cmhVar.f());
                            }
                            throw new IOException("Tags are currently unsupported");
                        }
                        long d = cmhVar.d();
                        if (d <= 1000) {
                            b(b, d);
                            int i2 = (int) d;
                            uk9[] uk9VarArr = new uk9[i2];
                            nlh nlhVar = null;
                            int i3 = 0;
                            while (i3 < d) {
                                nlh a = a(cmhVar);
                                if (nlhVar != null && a.compareTo(nlhVar) <= 0) {
                                    throw new IOException("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + nlhVar.toString() + "\nCurrent key: " + a.toString());
                                }
                                uk9VarArr[i3] = new uk9(a, a(cmhVar), false, (byte) 28);
                                i3++;
                                nlhVar = a;
                            }
                            TreeMap treeMap = new TreeMap();
                            while (i < i2) {
                                uk9 uk9Var = uk9VarArr[i];
                                if (!treeMap.containsKey((nlh) uk9Var.b)) {
                                    treeMap.put((nlh) uk9Var.b, (nlh) uk9Var.c);
                                    i++;
                                } else {
                                    throw new IOException("Attempted to add duplicate key to canonical CBOR Map.");
                                }
                            }
                            return new ykh(npg.c(treeMap));
                        }
                        throw new IOException("Parser being asked to read a large CBOR map");
                    }
                    long a2 = cmhVar.a();
                    if (a2 <= 1000) {
                        b(b, a2);
                        nlh[] nlhVarArr = new nlh[(int) a2];
                        while (i < a2) {
                            nlhVarArr[i] = a(cmhVar);
                            i++;
                        }
                        return new sjh(xng.B(nlhVarArr));
                    }
                    throw new IOException("Parser being asked to read a large CBOR array");
                } catch (IOException | RuntimeException e2) {
                    throw new kkh(e2);
                }
            }
            throw new IOException("Parser being asked to parse an empty input stream");
        } catch (IOException e3) {
            throw new kkh(e3);
        }
    }

    public static final void b(byte b, long j) {
        switch (b) {
            case 24:
                if (j >= 24) {
                    return;
                }
                throw new IOException(nu8.n(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
            case 25:
                if (j < 256) {
                    throw new IOException(nu8.n(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case 26:
                if (j < 65536) {
                    throw new IOException(nu8.n(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case 27:
                if (j < 4294967296L) {
                    throw new IOException(nu8.n(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }
    }
}
