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
public final class zr6 implements Runnable {
    public final byte a;
    public final as6 b;

    public zr6(as6 as6Var, byte b) {
        this.a = b;
        this.b = as6Var;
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
        as6 as6Var = this.b;
        switch (b2) {
            case 0:
                bf bfVar = as6Var.b;
                l5 l5Var = as6Var.a;
                try {
                    if (bfVar.isShowing()) {
                        bfVar.dismiss();
                        b = 1;
                    } else {
                        b = 1;
                        as6Var.h = true;
                    }
                    if (as6Var.s != null) {
                        pm.h3(new zr6(as6Var, b));
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                int i2 = l5Var.a;
                ws7.f(i2).n(as6Var, 145);
                ws7.f(i2).n(as6Var, 144);
                ws7.f(i2).n(as6Var, 146);
                return;
            case 1:
                as6Var.s.a(as6Var.n);
                return;
            case 2:
                if (!as6Var.h) {
                    as6Var.b.show();
                    return;
                }
                return;
            case 3:
                AtomicBoolean atomicBoolean = as6Var.x;
                boolean z2 = as6Var.w;
                l5 l5Var2 = as6Var.a;
                ArrayList arrayList = as6Var.c;
                try {
                    byte b3 = 21;
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                z77 z77Var = (z77) arrayList.get(i3);
                                if (!as6Var.b(z77Var)) {
                                    String str2 = z77Var.k.attachPath;
                                    TLRPC.Document I0 = z77Var.I0();
                                    TLRPC.Document document = z77Var.o3;
                                    if (document != null) {
                                        str2 = null;
                                        I0 = document;
                                    }
                                    String D = le4.D(I0);
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (TextUtils.isEmpty(str2)) {
                                        le4.I(l5Var2.a);
                                        mfc r1 = z77.r1(z77Var);
                                        TLRPC.Document document2 = z77Var.o3;
                                        if (document2 != null) {
                                            file6 = le4.M(document2, null, false, true);
                                        } else {
                                            File P = le4.P(z77Var.k, false, true);
                                            if (r1 instanceof rfc) {
                                                rfc rfcVar = (rfc) r1;
                                                if (!rfcVar.alt_documents.isEmpty()) {
                                                    file6 = le4.M(rfcVar.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file6 = P;
                                        }
                                        str2 = file6.toString();
                                    }
                                    File file7 = new File(str2);
                                    if (!file7.exists()) {
                                        as6Var.r = new CountDownLatch(1);
                                        pm.h3(new mj6(as6Var, z77Var, b3));
                                        as6Var.r.await();
                                    }
                                    if (!as6Var.f) {
                                        if (!file7.exists()) {
                                            le4.I(l5Var2.a);
                                            file7 = le4.M(z77Var.k, null, true, true);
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
                                            qe4.b(sb.toString());
                                        }
                                        if (file7 != null && file7.exists()) {
                                            if (z77Var.u4() && z77Var.p2() != null) {
                                                file4 = tr9.a(z77Var, file7, atomicBoolean, new tr4(as6Var, as6Var.e, (byte) 1));
                                            } else {
                                                file4 = null;
                                            }
                                            if (!as6Var.f) {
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
                                                as6Var.n++;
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
                                    z77 z77Var2 = (z77) arrayList.get(i4);
                                    if (!as6Var.b(z77Var2)) {
                                        TLRPC.Document I02 = z77Var2.I0();
                                        TLRPC.Document document3 = z77Var2.o3;
                                        if (document3 != null) {
                                            I02 = document3;
                                        }
                                        String D2 = le4.D(I02);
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
                                        String str3 = z77Var2.k.attachPath;
                                        if (z77Var2.o3 != null) {
                                            str3 = null;
                                        }
                                        if (str3 != null && str3.length() > 0 && !new File(str3).exists()) {
                                            str3 = null;
                                        }
                                        if (z77Var2.o3 != null) {
                                            le4.I(l5Var2.a);
                                            file = null;
                                            file2 = le4.M(z77Var2.o3, null, false, true);
                                        } else {
                                            file = null;
                                            if (str3 == null || str3.length() == 0) {
                                                le4.I(l5Var2.a);
                                                str3 = le4.P(z77Var2.k, false, true).toString();
                                            }
                                            file2 = new File(str3);
                                        }
                                        if (!file2.exists()) {
                                            as6Var.r = new CountDownLatch(1);
                                            pm.h3(new mj6(as6Var, z77Var2, (byte) 21));
                                            as6Var.r.await();
                                        }
                                        if (file2.exists()) {
                                            if (z77Var2.u4() && z77Var2.p2() != null) {
                                                file3 = tr9.a(z77Var2, file2, atomicBoolean, new tr4(as6Var, as6Var.e, (byte) 1));
                                            } else {
                                                file3 = file;
                                            }
                                            if (as6Var.f) {
                                                file8.delete();
                                            } else {
                                                if (file3 != null) {
                                                    file2 = file3;
                                                }
                                                as6Var.a(file2, file8, z77Var2.y1());
                                                if (file3 != null) {
                                                    file3.delete();
                                                }
                                                as6Var.n++;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                    i4++;
                                }
                            }
                        }
                        if (as6Var.d.isEmpty()) {
                            pm.h3(new zr6(as6Var, (byte) 0));
                            return;
                        }
                        return;
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                        qe4.g(e, z);
                        return;
                    }
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            default:
                try {
                    as6Var.b.dismiss();
                    return;
                } catch (Exception e4) {
                    qe4.g(e4, true);
                    return;
                }
        }
    }
}
