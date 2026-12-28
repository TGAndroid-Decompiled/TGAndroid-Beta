package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
public abstract class x68 {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', ' ', '$', '%', '*', '+', '-', '.', '/', ':'};

    public static void a(pl0 pl0Var, StringBuilder sb, int i, boolean z) {
        while (i > 1) {
            if (pl0Var.d() >= 11) {
                int f = pl0Var.f(11);
                sb.append(g(f / 45));
                sb.append(g(f % 45));
                i -= 2;
            } else {
                throw et4.a();
            }
        }
        if (i == 1) {
            if (pl0Var.d() >= 6) {
                sb.append(g(pl0Var.f(6)));
            } else {
                throw et4.a();
            }
        }
        if (z) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i2 = length + 1;
                        if (sb.charAt(i2) == '%') {
                            sb.deleteCharAt(i2);
                        }
                    }
                    sb.setCharAt(length, (char) 29);
                }
            }
        }
    }

    public static void b(defpackage.pl0 r24, java.lang.StringBuilder r25, int r26, defpackage.yl1 r27, java.util.ArrayList r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x68.b(pl0, java.lang.StringBuilder, int, yl1, java.util.ArrayList):void");
    }

    public static void c(pl0 pl0Var, StringBuilder sb, int i) {
        int i2;
        if (glb.c != null) {
            if (i * 13 <= pl0Var.d()) {
                byte[] bArr = new byte[i << 1];
                int i3 = 0;
                while (i > 0) {
                    int f = pl0Var.f(13);
                    int i4 = f / 96;
                    int i5 = f % 96;
                    if (i4 <= 84 && i5 <= 93) {
                        if (i4 < 10) {
                            i2 = 161;
                        } else {
                            i2 = 166;
                        }
                        bArr[i3] = (byte) (i4 + i2);
                        bArr[i3 + 1] = (byte) (i5 + 161);
                        i3 += 2;
                        i--;
                    } else {
                        throw et4.a();
                    }
                }
                sb.append(new String(bArr, glb.c));
                return;
            }
            throw et4.a();
        }
        throw et4.a();
    }

    public static void d(pl0 pl0Var, StringBuilder sb, int i) {
        int i2;
        if (glb.b != null) {
            if (i * 13 <= pl0Var.d()) {
                byte[] bArr = new byte[i << 1];
                int i3 = 0;
                while (i > 0) {
                    int f = pl0Var.f(13);
                    int i4 = f / 192;
                    int i5 = (f % 192) + 64;
                    if (i5 != 127 && i5 <= 252) {
                        if (i4 < 31) {
                            i2 = 129;
                        } else {
                            i2 = 193;
                        }
                        bArr[i3] = (byte) (i4 + i2);
                        bArr[i3 + 1] = (byte) i5;
                        i3 += 2;
                        i--;
                    } else {
                        throw et4.a();
                    }
                }
                sb.append(new String(bArr, glb.b));
                return;
            }
            throw et4.a();
        }
        throw et4.a();
    }

    public static void e(pl0 pl0Var, StringBuilder sb, int i) {
        while (i >= 3) {
            if (pl0Var.d() >= 10) {
                int f = pl0Var.f(10);
                if (f < 1000) {
                    sb.append(g(f / 100));
                    sb.append(g((f / 10) % 10));
                    sb.append(g(f % 10));
                    i -= 3;
                } else {
                    throw et4.a();
                }
            } else {
                throw et4.a();
            }
        }
        if (i == 2) {
            if (pl0Var.d() >= 7) {
                int f2 = pl0Var.f(7);
                if (f2 < 100) {
                    sb.append(g(f2 / 10));
                    sb.append(g(f2 % 10));
                    return;
                }
                throw et4.a();
            }
            throw et4.a();
        } else if (i == 1) {
            if (pl0Var.d() >= 4) {
                int f3 = pl0Var.f(4);
                if (f3 < 10) {
                    sb.append(g(f3));
                    return;
                }
                throw et4.a();
            }
            throw et4.a();
        }
    }

    public static o9f f(Bundle bundle) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable("android.support.v4.media.session.SESSION_TOKEN2");
            if (bundle2 != null) {
                bundle2.setClassLoader(x68.class.getClassLoader());
                Parcelable parcelable = bundle2.getParcelable("a");
                if (parcelable instanceof ParcelImpl) {
                    return ((ParcelImpl) parcelable).a;
                }
                throw new IllegalArgumentException("Invalid parcel");
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public static char g(int i) {
        if (i < 45) {
            return a[i];
        }
        throw et4.a();
    }
}
