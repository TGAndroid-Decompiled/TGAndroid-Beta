package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class x43 implements fu6, h04, vid {
    public final Context a;

    public x43(Context context, byte b) {
        switch (b) {
            case 2:
                this.a = context.getApplicationContext();
                return;
            default:
                context.getClass();
                this.a = context;
                return;
        }
    }

    @Override
    public final Object a() {
        return this.a;
    }

    @Override
    public final gu6 b(eq eqVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 || ((context = this.a) != null && i >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            int h = yn7.h(((is4) eqVar.c).t);
            rtd.e("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(spc.K(h)));
            oy oyVar = new oy(new ny(h, (byte) 0), new ny(h, (byte) 1));
            oyVar.b = true;
            return oyVar.b(eqVar);
        }
        return new mo7((byte) 27).b(eqVar);
    }

    @Override
    public final void c(mye myeVar) {
        zt2 zt2Var = new zt2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), zt2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new n13(this, myeVar, threadPoolExecutor, (byte) 19));
    }

    public final Object d(Context context, i43 i43Var, w98 w98Var) {
        gc1 gc1Var = new gc1(1, m4f.a(w98Var));
        gc1Var.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        gc1Var.u(new v43(cancellationSignal, (byte) 0));
        vx9 vx9Var = new vx9(gc1Var, (byte) 27);
        tc tcVar = new tc((byte) 1);
        context.getClass();
        a53 a = fl0.a(new fl0(this.a, (byte) 1), i43Var);
        if (a == null) {
            vx9Var.b(new k33("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            vx9Var.b(new k33("createCredential is not supported on this device", (byte) 3));
        } else {
            a.onCreateCredential(context, i43Var, cancellationSignal, tcVar, vx9Var);
        }
        return gc1Var.q();
    }

    public final void e(Context context, xz4 xz4Var, CancellationSignal cancellationSignal, Executor executor, w43 w43Var) {
        executor.getClass();
        a53 a = fl0.a(new fl0(context, (byte) 1), xz4Var);
        if (a == null) {
            w43Var.b(new uz4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else {
            a.onGetCredential(context, xz4Var, cancellationSignal, executor, w43Var);
        }
    }

    public x43(Context context, char c) {
        this.a = context;
    }
}
