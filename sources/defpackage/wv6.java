package defpackage;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class wv6 implements Runnable {
    public final byte a;
    public final xv6 b;

    public wv6(xv6 xv6Var, byte b) {
        this.a = b;
        this.b = xv6Var;
    }

    @Override
    public final void run() {
        byte b;
        boolean z;
        File externalStoragePublicDirectory;
        File file;
        File file2;
        File file3;
        String str;
        File file4;
        int i;
        File file5;
        String absolutePath;
        File file6;
        byte b2 = this.a;
        xv6 xv6Var = this.b;
        switch (b2) {
            case 0:
                ze zeVar = xv6Var.b;
                j5 j5Var = xv6Var.a;
                try {
                    if (zeVar.isShowing()) {
                        zeVar.dismiss();
                        b = 1;
                    } else {
                        b = 1;
                        xv6Var.h = true;
                    }
                    if (xv6Var.s != null) {
                        nm.h3(new wv6(xv6Var, b));
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                int i2 = j5Var.a;
                ex7.f(i2).n(xv6Var, 145);
                ex7.f(i2).n(xv6Var, 144);
                ex7.f(i2).n(xv6Var, 146);
                return;
            case 1:
                xv6Var.s.a(xv6Var.n);
                return;
            case 2:
                if (!xv6Var.h) {
                    xv6Var.b.show();
                    return;
                }
                return;
            case 3:
                AtomicBoolean atomicBoolean = xv6Var.x;
                boolean z2 = xv6Var.w;
                j5 j5Var2 = xv6Var.a;
                ArrayList arrayList = xv6Var.c;
                try {
                    byte b3 = 21;
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                dc7 dc7Var = (dc7) arrayList.get(i3);
                                if (!xv6Var.b(dc7Var)) {
                                    String str2 = dc7Var.k.attachPath;
                                    TLRPC.Document I0 = dc7Var.I0();
                                    TLRPC.Document document = dc7Var.o3;
                                    if (document != null) {
                                        str2 = null;
                                        I0 = document;
                                    }
                                    String D = pg4.D(I0);
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (TextUtils.isEmpty(str2)) {
                                        pg4.I(j5Var2.a);
                                        TLRPC.MessageMedia r1 = dc7.r1(dc7Var);
                                        TLRPC.Document document2 = dc7Var.o3;
                                        if (document2 != null) {
                                            file6 = pg4.M(document2, null, false, true);
                                        } else {
                                            File P = pg4.P(dc7Var.k, false, true);
                                            if (r1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) r1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file6 = pg4.M(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file6 = P;
                                        }
                                        str2 = file6.toString();
                                    }
                                    File file7 = new File(str2);
                                    if (!file7.exists()) {
                                        xv6Var.r = new CountDownLatch(1);
                                        nm.h3(new dn6(xv6Var, dc7Var, b3));
                                        xv6Var.r.await();
                                    }
                                    if (!xv6Var.f) {
                                        if (!file7.exists()) {
                                            pg4.I(j5Var2.a);
                                            file7 = pg4.M(dc7Var.k, null, true, true);
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("saving file: correcting path from ");
                                            sb.append(str2);
                                            sb.append(" to ");
                                            if (file7 == null) {
                                                absolutePath = null;
                                            } else {
                                                absolutePath = file7.getAbsolutePath();
                                            }
                                            sb.append(absolutePath);
                                            ug4.b(sb.toString());
                                        }
                                        if (file7 != null && file7.exists()) {
                                            if (dc7Var.u4() && dc7Var.p2() != null) {
                                                file4 = sx9.a(dc7Var, file7, atomicBoolean, new hu4(xv6Var, xv6Var.e, (byte) 1));
                                            } else {
                                                file4 = null;
                                            }
                                            if (!xv6Var.f) {
                                                if (z2) {
                                                    i = 3;
                                                } else {
                                                    i = 2;
                                                }
                                                if (file4 != null) {
                                                    file5 = file4;
                                                } else {
                                                    file5 = file7;
                                                }
                                                if (D == null) {
                                                    D = file7.getName();
                                                }
                                                MediaController.c0(i, file5, D);
                                                if (file4 != null) {
                                                    file4.delete();
                                                }
                                                xv6Var.n++;
                                            }
                                        }
                                    }
                                }
                                i3++;
                                b3 = 21;
                            }
                        } else {
                            if (z2) {
                                externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC);
                            } else {
                                externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                            }
                            externalStoragePublicDirectory.mkdir();
                            int size2 = arrayList.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 < size2) {
                                    dc7 dc7Var2 = (dc7) arrayList.get(i4);
                                    if (!xv6Var.b(dc7Var2)) {
                                        TLRPC.Document I02 = dc7Var2.I0();
                                        TLRPC.Document document3 = dc7Var2.o3;
                                        if (document3 != null) {
                                            I02 = document3;
                                        }
                                        String D2 = pg4.D(I02);
                                        File file8 = new File(externalStoragePublicDirectory, D2);
                                        if (file8.exists()) {
                                            int lastIndexOf = D2.lastIndexOf(46);
                                            for (int i5 = 0; i5 < 10; i5++) {
                                                if (lastIndexOf != -1) {
                                                    str = D2.substring(0, lastIndexOf) + "(" + (i5 + 1) + ")" + D2.substring(lastIndexOf);
                                                } else {
                                                    str = D2 + "(" + (i5 + 1) + ")";
                                                }
                                                file8 = new File(externalStoragePublicDirectory, str);
                                                if (file8.exists()) {
                                                }
                                            }
                                        }
                                        if (!file8.exists()) {
                                            file8.createNewFile();
                                        }
                                        String str3 = dc7Var2.k.attachPath;
                                        if (dc7Var2.o3 != null) {
                                            str3 = null;
                                        }
                                        if (str3 != null && str3.length() > 0 && !new File(str3).exists()) {
                                            str3 = null;
                                        }
                                        if (dc7Var2.o3 != null) {
                                            pg4.I(j5Var2.a);
                                            file = null;
                                            file2 = pg4.M(dc7Var2.o3, null, false, true);
                                        } else {
                                            file = null;
                                            if (str3 == null || str3.length() == 0) {
                                                pg4.I(j5Var2.a);
                                                str3 = pg4.P(dc7Var2.k, false, true).toString();
                                            }
                                            file2 = new File(str3);
                                        }
                                        if (!file2.exists()) {
                                            xv6Var.r = new CountDownLatch(1);
                                            nm.h3(new dn6(xv6Var, dc7Var2, (byte) 21));
                                            xv6Var.r.await();
                                        }
                                        if (file2.exists()) {
                                            if (dc7Var2.u4() && dc7Var2.p2() != null) {
                                                file3 = sx9.a(dc7Var2, file2, atomicBoolean, new hu4(xv6Var, xv6Var.e, (byte) 1));
                                            } else {
                                                file3 = file;
                                            }
                                            if (xv6Var.f) {
                                                file8.delete();
                                            } else {
                                                if (file3 != null) {
                                                    file2 = file3;
                                                }
                                                xv6Var.a(file2, file8, dc7Var2.y1());
                                                if (file3 != null) {
                                                    file3.delete();
                                                }
                                                xv6Var.n++;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                    i4++;
                                }
                            }
                        }
                        if (xv6Var.d.isEmpty()) {
                            nm.h3(new wv6(xv6Var, (byte) 0));
                            return;
                        }
                        return;
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                        ug4.g(e, z);
                        return;
                    }
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            default:
                try {
                    xv6Var.b.dismiss();
                    return;
                } catch (Exception e4) {
                    ug4.g(e4, true);
                    return;
                }
        }
    }
}
