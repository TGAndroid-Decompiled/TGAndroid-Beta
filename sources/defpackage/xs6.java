package defpackage;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class xs6 implements Runnable {
    public final byte a;
    public final ys6 b;

    public xs6(ys6 ys6Var, byte b) {
        this.a = b;
        this.b = ys6Var;
    }

    @Override
    public final void run() {
        boolean z;
        File externalStoragePublicDirectory;
        File file;
        String str;
        int i;
        String absolutePath;
        File file2;
        byte b = this.a;
        ys6 ys6Var = this.b;
        switch (b) {
            case 0:
                ys6Var.s.a(ys6Var.n);
                return;
            case 1:
                if (!ys6Var.h) {
                    ys6Var.b.show();
                    return;
                }
                return;
            case 2:
                boolean z2 = ys6Var.w;
                k5 k5Var = ys6Var.a;
                ArrayList arrayList = ys6Var.c;
                try {
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            int size = arrayList.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                k97 k97Var = (k97) arrayList.get(i2);
                                if (!ys6Var.b(k97Var)) {
                                    String str2 = k97Var.k.attachPath;
                                    TLRPC.Document F0 = k97Var.F0();
                                    TLRPC.Document document = k97Var.f3;
                                    if (document != null) {
                                        str2 = null;
                                        F0 = document;
                                    }
                                    String C = df4.C(F0);
                                    if (str2 != null && str2.length() > 0 && !new File(str2).exists()) {
                                        str2 = null;
                                    }
                                    if (TextUtils.isEmpty(str2)) {
                                        df4.H(k5Var.a);
                                        TLRPC.MessageMedia n1 = k97.n1(k97Var);
                                        TLRPC.Document document2 = k97Var.f3;
                                        if (document2 != null) {
                                            file2 = df4.L(document2, null, false, true);
                                        } else {
                                            File O = df4.O(k97Var.k, false, true);
                                            if (n1 instanceof TLRPC.TL_messageMediaDocument) {
                                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) n1;
                                                if (!tL_messageMediaDocument.alt_documents.isEmpty()) {
                                                    file2 = df4.L(tL_messageMediaDocument.alt_documents.get(0), null, false, true);
                                                }
                                            }
                                            file2 = O;
                                        }
                                        str2 = file2.toString();
                                    }
                                    File file3 = new File(str2);
                                    if (!file3.exists()) {
                                        ys6Var.r = new CountDownLatch(1);
                                        ul.e3(new qq6(ys6Var, k97Var, (byte) 6));
                                        ys6Var.r.await();
                                    }
                                    if (!ys6Var.f) {
                                        if (!file3.exists()) {
                                            df4.H(k5Var.a);
                                            file3 = df4.L(k97Var.k, null, true, true);
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("saving file: correcting path from ");
                                            sb.append(str2);
                                            sb.append(" to ");
                                            if (file3 == null) {
                                                absolutePath = null;
                                            } else {
                                                absolutePath = file3.getAbsolutePath();
                                            }
                                            sb.append(absolutePath);
                                            if4.b(sb.toString());
                                        }
                                        if (file3 != null && file3.exists()) {
                                            if (z2) {
                                                i = 3;
                                            } else {
                                                i = 2;
                                            }
                                            MediaController.h0(i, file3, C);
                                            ys6Var.n++;
                                        }
                                    }
                                }
                            }
                        } else {
                            if (z2) {
                                externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC);
                            } else {
                                externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                            }
                            externalStoragePublicDirectory.mkdir();
                            int size2 = arrayList.size();
                            for (int i3 = 0; i3 < size2; i3++) {
                                k97 k97Var2 = (k97) arrayList.get(i3);
                                if (!ys6Var.b(k97Var2)) {
                                    TLRPC.Document F02 = k97Var2.F0();
                                    TLRPC.Document document3 = k97Var2.f3;
                                    if (document3 != null) {
                                        F02 = document3;
                                    }
                                    String C2 = df4.C(F02);
                                    File file4 = new File(externalStoragePublicDirectory, C2);
                                    if (file4.exists()) {
                                        int lastIndexOf = C2.lastIndexOf(46);
                                        for (int i4 = 0; i4 < 10; i4++) {
                                            if (lastIndexOf != -1) {
                                                str = C2.substring(0, lastIndexOf) + "(" + (i4 + 1) + ")" + C2.substring(lastIndexOf);
                                            } else {
                                                str = C2 + "(" + (i4 + 1) + ")";
                                            }
                                            file4 = new File(externalStoragePublicDirectory, str);
                                            if (file4.exists()) {
                                            }
                                        }
                                    }
                                    if (!file4.exists()) {
                                        file4.createNewFile();
                                    }
                                    String str3 = k97Var2.k.attachPath;
                                    if (k97Var2.f3 != null) {
                                        str3 = null;
                                    }
                                    if (str3 != null && str3.length() > 0 && !new File(str3).exists()) {
                                        str3 = null;
                                    }
                                    if (k97Var2.f3 != null) {
                                        df4.H(k5Var.a);
                                        file = df4.L(k97Var2.f3, null, false, true);
                                    } else {
                                        if (str3 == null || str3.length() == 0) {
                                            df4.H(k5Var.a);
                                            str3 = df4.O(k97Var2.k, false, true).toString();
                                        }
                                        file = new File(str3);
                                    }
                                    if (!file.exists()) {
                                        ys6Var.r = new CountDownLatch(1);
                                        ul.e3(new qq6(ys6Var, k97Var2, (byte) 6));
                                        ys6Var.r.await();
                                    }
                                    if (file.exists()) {
                                        ys6Var.a(file, file4, k97Var2.u1());
                                        ys6Var.n++;
                                    }
                                }
                            }
                        }
                        if (ys6Var.d.isEmpty()) {
                            ul.e3(new xs6(ys6Var, (byte) 4));
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        if4.g(e, z);
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
            case 3:
                try {
                    ys6Var.b.dismiss();
                    return;
                } catch (Exception e3) {
                    if4.g(e3, true);
                    return;
                }
            default:
                wd wdVar = ys6Var.b;
                k5 k5Var2 = ys6Var.a;
                try {
                    if (wdVar.isShowing()) {
                        wdVar.dismiss();
                    } else {
                        ys6Var.h = true;
                    }
                    if (ys6Var.s != null) {
                        ul.e3(new xs6(ys6Var, (byte) 0));
                    }
                } catch (Exception e4) {
                    if4.g(e4, true);
                }
                int i5 = k5Var2.a;
                yt7.f(i5).n(ys6Var, 145);
                yt7.f(i5).n(ys6Var, 144);
                yt7.f(i5).n(ys6Var, 146);
                return;
        }
    }
}
