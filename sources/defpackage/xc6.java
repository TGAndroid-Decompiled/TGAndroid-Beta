package defpackage;

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class xc6 implements xd0 {
    public final dh9 a;
    public final int b;

    public xc6(int i, dh9 dh9Var) {
        this.b = i;
        this.a = dh9Var;
    }

    public static xc6 b(int i, o58 o58Var) {
        String str;
        int i2;
        xd0 albVar;
        String str2;
        int i3 = 4;
        l5e.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i4 = o58Var.c;
        int i5 = -2;
        int i6 = 0;
        while (o58Var.a() > 8) {
            int o = o58Var.o();
            int o2 = o58Var.b + o58Var.o();
            o58Var.M(o2);
            if (o == 1414744396) {
                albVar = b(o58Var.o(), o58Var);
            } else {
                ce0 ce0Var = null;
                switch (o) {
                    case 1718776947:
                        if (i5 == 2) {
                            o58Var.O(i3);
                            int o3 = o58Var.o();
                            int o4 = o58Var.o();
                            o58Var.O(i3);
                            int o5 = o58Var.o();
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
                                j10.p(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                albVar = ce0Var;
                                break;
                            } else {
                                rr4 rr4Var = new rr4();
                                rr4Var.z = o3;
                                rr4Var.A = o4;
                                rr4Var.s = tl7.n(str2);
                                albVar = new alb(new sr4(rr4Var));
                                break;
                            }
                        } else {
                            if (i5 == 1) {
                                int t = o58Var.t();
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
                                    j10.p(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                } else {
                                    int t2 = o58Var.t();
                                    int o6 = o58Var.o();
                                    o58Var.O(6);
                                    int t3 = o58Var.t();
                                    String str3 = nkc.a;
                                    int F = nkc.F(t3, ByteOrder.LITTLE_ENDIAN);
                                    if (o58Var.a() > 0) {
                                        i2 = o58Var.t();
                                    } else {
                                        i2 = 0;
                                    }
                                    rr4 rr4Var2 = new rr4();
                                    rr4Var2.s = tl7.n(str);
                                    rr4Var2.M = t2;
                                    rr4Var2.O = o6;
                                    if (str.equals("audio/raw") && F != 0) {
                                        rr4Var2.P = F;
                                    }
                                    if (str.equals("audio/mp4a-latm") && i2 > 0) {
                                        byte[] bArr = new byte[i2];
                                        o58Var.k(0, i2, bArr);
                                        rr4Var2.v = bu5.u(bArr);
                                    }
                                    albVar = new alb(new sr4(rr4Var2));
                                    break;
                                }
                            } else {
                                hod.f("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(nkc.K(i5)));
                            }
                            albVar = ce0Var;
                        }
                    case 1751742049:
                        int o7 = o58Var.o();
                        o58Var.O(8);
                        int o8 = o58Var.o();
                        int o9 = o58Var.o();
                        o58Var.O(i3);
                        o58Var.o();
                        o58Var.O(12);
                        albVar = new be0(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = o58Var.o();
                        o58Var.O(12);
                        o58Var.o();
                        int o11 = o58Var.o();
                        int o12 = o58Var.o();
                        o58Var.O(i3);
                        int o13 = o58Var.o();
                        int o14 = o58Var.o();
                        o58Var.O(i3);
                        ce0Var = new ce0(o10, o11, o12, o13, o14, o58Var.o());
                        albVar = ce0Var;
                        break;
                    case 1852994675:
                        albVar = new clb(o58Var.y(o58Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        albVar = ce0Var;
                        break;
                }
            }
            if (albVar != null) {
                if (albVar.getType() == 1752331379) {
                    i5 = ((ce0) albVar).a();
                }
                int i7 = i6 + 1;
                int b = ut5.b(objArr.length, i7);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i6] = albVar;
                i6 = i7;
            }
            o58Var.N(o2);
            o58Var.M(i4);
            i3 = 4;
        }
        return new xc6(i, bu5.o(i6, objArr));
    }

    public final xd0 a(Class cls) {
        zt5 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            xd0 xd0Var = (xd0) listIterator.next();
            if (xd0Var.getClass() == cls) {
                return xd0Var;
            }
        }
        return null;
    }

    @Override
    public final int getType() {
        return this.b;
    }
}
