package defpackage;

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class yd6 implements yd0 {
    public final li9 a;
    public final int b;

    public yd6(int i, li9 li9Var) {
        this.b = i;
        this.a = li9Var;
    }

    public static yd6 b(int i, v68 v68Var) {
        String str;
        int i2;
        yd0 ymbVar;
        String str2;
        int i3 = 4;
        w7e.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i4 = v68Var.c;
        int i5 = -2;
        int i6 = 0;
        while (v68Var.a() > 8) {
            int o = v68Var.o();
            int o2 = v68Var.b + v68Var.o();
            v68Var.M(o2);
            if (o == 1414744396) {
                ymbVar = b(v68Var.o(), v68Var);
            } else {
                de0 de0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i5 == 2) {
                            v68Var.O(i3);
                            int o3 = v68Var.o();
                            int o4 = v68Var.o();
                            v68Var.O(i3);
                            int o5 = v68Var.o();
                            switch (o5) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str2 = "video/mp4v-es";
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str2 = "video/avc";
                                    break;
                                case 842289229:
                                    str2 = "video/mp42";
                                    break;
                                case 859066445:
                                    str2 = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str2 = "video/mjpeg";
                                    break;
                                default:
                                    str2 = null;
                                    break;
                            }
                            if (str2 == null) {
                                ft8.q(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                ymbVar = de0Var;
                                break;
                            } else {
                                hs4 hs4Var = new hs4();
                                hs4Var.z = o3;
                                hs4Var.A = o4;
                                hs4Var.s = wm7.n(str2);
                                ymbVar = new ymb(new is4(hs4Var));
                                break;
                            }
                        } else {
                            if (i5 == 1) {
                                int t = v68Var.t();
                                if (t == 1) {
                                    str = "audio/raw";
                                } else if (t != 85) {
                                    if (t == 255) {
                                        str = "audio/mp4a-latm";
                                    } else if (t != 8192) {
                                        if (t != 8193) {
                                            str = null;
                                        } else {
                                            str = "audio/vnd.dts";
                                        }
                                    } else {
                                        str = "audio/ac3";
                                    }
                                } else {
                                    str = "audio/mpeg";
                                }
                                if (str == null) {
                                    ft8.q(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                } else {
                                    int t2 = v68Var.t();
                                    int o6 = v68Var.o();
                                    v68Var.O(6);
                                    int t3 = v68Var.t();
                                    String str3 = smc.a;
                                    int F = smc.F(t3, ByteOrder.LITTLE_ENDIAN);
                                    if (v68Var.a() > 0) {
                                        i2 = v68Var.t();
                                    } else {
                                        i2 = 0;
                                    }
                                    hs4 hs4Var2 = new hs4();
                                    hs4Var2.s = wm7.n(str);
                                    hs4Var2.M = t2;
                                    hs4Var2.O = o6;
                                    if (str.equals("audio/raw") && F != 0) {
                                        hs4Var2.P = F;
                                    }
                                    if (str.equals("audio/mp4a-latm") && i2 > 0) {
                                        byte[] bArr = new byte[i2];
                                        v68Var.k(0, i2, bArr);
                                        hs4Var2.v = bv5.u(bArr);
                                    }
                                    ymbVar = new ymb(new is4(hs4Var2));
                                    break;
                                }
                            } else {
                                nqd.f("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(smc.K(i5)));
                            }
                            ymbVar = de0Var;
                        }
                    case 1751742049:
                        int o7 = v68Var.o();
                        v68Var.O(8);
                        int o8 = v68Var.o();
                        int o9 = v68Var.o();
                        v68Var.O(i3);
                        v68Var.o();
                        v68Var.O(12);
                        ymbVar = new ce0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = v68Var.o();
                        v68Var.O(12);
                        v68Var.o();
                        int o11 = v68Var.o();
                        int o12 = v68Var.o();
                        v68Var.O(i3);
                        int o13 = v68Var.o();
                        int o14 = v68Var.o();
                        v68Var.O(i3);
                        de0Var = new de0(o10, o11, o12, o13, o14, v68Var.o());
                        ymbVar = de0Var;
                        break;
                    case 1852994675:
                        ymbVar = new anb(v68Var.y(v68Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        ymbVar = de0Var;
                        break;
                }
            }
            if (ymbVar != null) {
                if (ymbVar.getType() == 1752331379) {
                    i5 = ((de0) ymbVar).a();
                }
                int i7 = i6 + 1;
                int b = uu5.b(objArr.length, i7);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i6] = ymbVar;
                i6 = i7;
            }
            v68Var.N(o2);
            v68Var.M(i4);
            i3 = 4;
        }
        return new yd6(i, bv5.o(i6, objArr));
    }

    public final yd0 a(Class cls) {
        zu5 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            yd0 yd0Var = (yd0) listIterator.next();
            if (yd0Var.getClass() == cls) {
                return yd0Var;
            }
        }
        return null;
    }

    @Override
    public final int getType() {
        return this.b;
    }
}
