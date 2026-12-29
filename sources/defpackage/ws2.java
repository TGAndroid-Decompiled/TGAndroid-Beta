package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.Surface;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class ws2 implements exf, k55 {
    public final Object a;
    public final Object b;
    public Object c;

    public ws2(byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicInteger(0);
                this.c = new AtomicBoolean(false);
                this.a = new tm4((byte) 15);
                return;
            case 2:
            default:
                this.a = new Paint(2);
                this.b = new rma(Shader.TileMode.REPEAT);
                this.c = new float[4];
                return;
            case 3:
                this.a = new Paint(2);
                this.b = new Paint();
                this.c = new Paint(2);
                return;
        }
    }

    @Override
    public final void F0() {
        ((mef) this.a).f(new sg3(this, (byte) 3), true);
    }

    public final Task a(final Executor executor, final Callable callable, final CancellationToken cancellationToken) {
        boolean z;
        if (((AtomicInteger) this.b).get() > 0) {
            z = true;
        } else {
            z = false;
        }
        ryh.k(z);
        if (cancellationToken.isCancellationRequested()) {
            return Tasks.forCanceled();
        }
        final CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        ((tm4) this.a).R(new Runnable() {
            @Override
            public final void run() {
                Callable callable2 = callable;
                TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                ws2 ws2Var = ws2.this;
                AtomicBoolean atomicBoolean = (AtomicBoolean) ws2Var.c;
                CancellationToken cancellationToken2 = cancellationToken;
                boolean isCancellationRequested = cancellationToken2.isCancellationRequested();
                CancellationTokenSource cancellationTokenSource2 = cancellationTokenSource;
                try {
                    if (isCancellationRequested) {
                        cancellationTokenSource2.cancel();
                        return;
                    }
                    try {
                        if (!atomicBoolean.get()) {
                            ws2Var.h();
                            atomicBoolean.set(true);
                        }
                        if (cancellationToken2.isCancellationRequested()) {
                            cancellationTokenSource2.cancel();
                            return;
                        }
                        Object call = callable2.call();
                        if (cancellationToken2.isCancellationRequested()) {
                            cancellationTokenSource2.cancel();
                        } else {
                            taskCompletionSource2.setResult(call);
                        }
                    } catch (RuntimeException e) {
                        throw new eo7("Internal error has occurred when executing ML Kit tasks", e);
                    }
                } catch (Exception e2) {
                    if (cancellationToken2.isCancellationRequested()) {
                        cancellationTokenSource2.cancel();
                    } else {
                        taskCompletionSource2.setException(e2);
                    }
                }
            }
        }, new Executor() {
            @Override
            public final void execute(Runnable runnable) {
                try {
                    executor.execute(runnable);
                } catch (RuntimeException e) {
                    if (cancellationToken.isCancellationRequested()) {
                        cancellationTokenSource.cancel();
                    } else {
                        taskCompletionSource.setException(e);
                    }
                    throw e;
                }
            }
        });
        return taskCompletionSource.getTask();
    }

    public final void b(Canvas canvas, Bitmap bitmap, rwf rwfVar) {
        Paint paint = (Paint) this.c;
        paint.setShader(null);
        paint.setColor(-16777216);
        paint.setAlpha(rwfVar.a);
        RectF rectF = rwfVar.b;
        float f = rwfVar.e;
        float width = bitmap.getWidth() * f;
        float height = bitmap.getHeight() * f;
        int floor = (int) Math.floor((rectF.left - rwfVar.f) / width);
        int ceil = (int) Math.ceil((rectF.right - rwfVar.f) / width);
        int ceil2 = (int) Math.ceil((rectF.bottom - rwfVar.g) / height);
        for (int floor2 = (int) Math.floor((rectF.top - rwfVar.g) / height); floor2 < ceil2; floor2++) {
            for (int i = floor; i < ceil; i++) {
                canvas.save();
                canvas.translate((i * width) + rwfVar.f, (floor2 * height) + rwfVar.g);
                canvas.scale(f, f);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, rwf rwfVar) {
        int i = rwfVar.a;
        Paint paint = (Paint) this.a;
        if (i >= 255) {
            paint.setXfermode(at2.a);
            paint.setAlpha(255);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(rwfVar.a);
        }
        canvas.drawRect(rwfVar.b, paint);
    }

    public void e() {
        synchronized (this.b) {
            sg3 sg3Var = (sg3) this.c;
            if (sg3Var != null) {
                ((mef) this.a).g(sg3Var);
            }
        }
    }

    public Surface f() {
        throw new UnsupportedOperationException();
    }

    public int g() {
        return 0;
    }

    public abstract void h();

    public void i(Bitmap bitmap, kw4 kw4Var, kv2 kv2Var) {
        throw new UnsupportedOperationException();
    }

    public void j(int i, long j) {
        throw new UnsupportedOperationException();
    }

    public void k(kw4 kw4Var) {
        throw new UnsupportedOperationException();
    }

    public final void o(sg3 sg3Var) {
        synchronized (this.b) {
            this.c = sg3Var;
        }
    }

    public void p(zq7 zq7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void q(nf3 nf3Var);

    public final boolean r(Bitmap bitmap, rwf rwfVar) {
        rma rmaVar = (rma) this.b;
        boolean c = rmaVar.c(bitmap);
        rmaVar.d.setLocalMatrix(rwfVar.d);
        Matrix matrix = rwfVar.d;
        float[] fArr = (float[]) this.c;
        rma.d(matrix, fArr);
        boolean z = false;
        if (rma.a(fArr[0]) && rma.a(fArr[1])) {
            z = true;
        }
        rmaVar.b(z);
        return c;
    }

    public void s() {
        ((mef) this.a).f(new sg3(this, (byte) 1), true);
    }

    public final void t(Executor executor) {
        boolean z;
        if (((AtomicInteger) this.b).get() > 0) {
            z = true;
        } else {
            z = false;
        }
        ryh.k(z);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ((tm4) this.a).R(new ay4(this, taskCompletionSource, (byte) 22), executor);
        taskCompletionSource.getTask();
    }

    public void d() {
    }

    public void l() {
    }

    public void m() {
    }

    public void I(n55 n55Var) {
    }

    public void n(kw4 kw4Var, boolean z) {
    }

    public ws2(mef mefVar) {
        this.a = mefVar;
        this.b = new Object();
    }
}
