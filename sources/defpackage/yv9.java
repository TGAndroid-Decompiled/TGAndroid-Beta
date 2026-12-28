package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
public abstract class yv9 {
    public static File a(xa7 xa7Var, File file, AtomicBoolean atomicBoolean, d8f d8fVar) {
        int i;
        xx9 xx9Var;
        xx9 xx9Var2;
        if (xa7Var != null && xa7Var.t4() && xa7Var.o2() != null && file.exists()) {
            long[] d = ssh.d(file);
            if (d != null) {
                i = (int) d[0];
            } else {
                i = 0;
            }
            if (i > 0) {
                h1d o2 = xa7Var.o2();
                if (i <= 0) {
                    i = 30;
                }
                TLRPC.TL_documentAttributeVideo V1 = xa7.V1(xa7Var.I0());
                if (o2 != null && V1 != null) {
                    xx9Var2 = xx9.c(o2, V1.w, V1.h, i);
                } else {
                    xx9Var2 = null;
                }
                xx9Var = xx9Var2;
            } else {
                xx9Var = null;
            }
            if (xx9Var != null) {
                File file2 = new File(nm.F0(), "round_export_" + xa7Var.I0().id + "_" + System.nanoTime() + ".mp4");
                HandlerThread handlerThread = new HandlerThread("RoundVideoExport");
                handlerThread.start();
                Handler handler = new Handler(handlerThread.getLooper());
                CountDownLatch countDownLatch = new CountDownLatch(1);
                boolean[] zArr = new boolean[1];
                eye[] eyeVarArr = new eye[1];
                handler.post(new qb5(file, xx9Var, eyeVarArr, handlerThread, zArr, countDownLatch, file2, handler, new wv9(eyeVarArr, countDownLatch, atomicBoolean, d8fVar, new Object(), handler), (byte) 4));
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                    handler.post(new vm9(eyeVarArr, (byte) 12));
                    Thread.currentThread().interrupt();
                }
                handlerThread.quitSafely();
                if (!zArr[0]) {
                    file2.delete();
                    return null;
                }
                return file2;
            }
        }
        return null;
    }
}
