package defpackage;

import android.content.Context;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.CancellationSignal;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;
public final class wk0 {
    public final Context a;

    public wk0(Context context, byte b) {
        switch (b) {
            case 1:
                context.getClass();
                this.a = context;
                return;
            default:
                this.a = context.getApplicationContext();
                return;
        }
    }

    public static b94 c(qq4 qq4Var, String str) {
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(str);
        String qq4Var2 = qq4Var.toString();
        String str2 = qq4Var.t;
        str2.getClass();
        return b94.c(illegalArgumentException, 3003, new k44(qq4Var2, (String) null, rj7.m(str2), true));
    }

    public final gb3 a(MediaFormat mediaFormat, qq4 qq4Var, Surface surface, boolean z, LogSessionId logSessionId) {
        mp4 mp4Var = vr5.b;
        wd9 wd9Var = wd9.e;
        qq4Var.t.getClass();
        try {
            Context context = this.a;
            ArrayList arrayList = new ArrayList(br6.g(qq4Var, false, false));
            Collections.sort(arrayList, new q01(new wq6(context, qq4Var, (byte) 1), (byte) 7));
            if (!arrayList.isEmpty()) {
                if (z) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        sq6 sq6Var = (sq6) arrayList.get(i);
                        if (!sq6Var.g) {
                            arrayList2.add(sq6Var);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        arrayList = arrayList2;
                    }
                }
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 31 && ((sq6) arrayList.get(0)).c.equals("video/dolby-vision")) {
                    mediaFormat.setInteger("color-transfer-request", 7);
                }
                if (i2 >= 35 && logSessionId != null) {
                    rz.B(mediaFormat, logSessionId);
                }
                ArrayList arrayList3 = new ArrayList();
                Context context2 = this.a;
                for (sq6 sq6Var2 : arrayList.subList(0, 1)) {
                    mediaFormat.setString("mime", sq6Var2.c);
                    try {
                        gb3 gb3Var = new gb3(context2, qq4Var, mediaFormat, sq6Var2.a, true, surface);
                        gb3Var.c();
                        return gb3Var;
                    } catch (b94 e) {
                        arrayList3.add(e);
                    }
                }
                throw ((b94) arrayList3.get(0));
            }
            throw c(qq4Var, "No decoders for format");
        } catch (yq6 e2) {
            log.e("DefaultDecoderFactory", "Error querying decoders", e2);
            throw c(qq4Var, "Querying codecs failed");
        }
    }

    public final Object b(Context context, b23 b23Var, p58 p58Var) {
        xb1 xb1Var = new xb1(1, c1i.a(p58Var));
        xb1Var.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        xb1Var.u(new o23(cancellationSignal, (byte) 0));
        dig digVar = new dig(xb1Var);
        mc mcVar = new mc((byte) 1);
        context.getClass();
        s23 b = e33.b(new e33(this.a, (byte) 0), b23Var);
        if (b == null) {
            digVar.f(new d13("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            digVar.f(new d13("createCredential is not supported on this device", (byte) 3));
        } else {
            b.onCreateCredential(context, b23Var, cancellationSignal, mcVar, digVar);
        }
        return xb1Var.q();
    }

    public final void d(Context context, dy4 dy4Var, CancellationSignal cancellationSignal, Executor executor, p23 p23Var) {
        executor.getClass();
        s23 b = e33.b(new e33(context, (byte) 0), dy4Var);
        if (b == null) {
            p23Var.f(new ay4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else {
            b.onGetCredential(context, dy4Var, cancellationSignal, executor, p23Var);
        }
    }

    public wk0(uh2 uh2Var) {
        this.a = (Context) uh2Var.b;
    }
}
