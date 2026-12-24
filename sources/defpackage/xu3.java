package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.io.IOException;
import java.util.concurrent.ScheduledExecutorService;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.webrtc.DtmfSender;
import org.webrtc.EglThread;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;
public final class xu3 implements NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, EglThread.ReleaseMonitor, xw4, kz4, Vector.TLDeserializer, xfc, ct2, gf6, hf6, vd, Continuation, OnFailureListener {
    public final byte a;

    public xu3(byte b) {
        this.a = b;
    }

    public static void d(Object obj, String str) {
        throw new IOException(str + obj);
    }

    public static void e(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    public static void f(String str, Throwable th) {
        throw new IllegalStateException(str, th);
    }

    @Override
    public final Object K(ko2 ko2Var) {
        switch (this.a) {
            case 11:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 12:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 13:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            default:
                m96 m96Var = ExecutorsRegistrar.a;
                return ilc.a;
        }
    }

    @Override
    public final b41 a(j41 j41Var) {
        return j41Var.k(false);
    }

    @Override
    public final Object apply(Object obj) {
        yka ykaVar = (yka) obj;
        String t = zka.b.t(ykaVar);
        t.getClass();
        ykaVar.getClass();
        Log.d("FirebaseSessions", "Session Event Type: SESSION_START");
        byte[] bytes = t.getBytes(tl1.a);
        bytes.getClass();
        return bytes;
    }

    @Override
    public final void c(Object obj, go4 go4Var) {
        ((oq8) obj).d(new nq8(go4Var));
    }

    @Override
    public final Object call(long j) {
        Integer lambda$interToneGap$4;
        lambda$interToneGap$4 = DtmfSender.lambda$interToneGap$4(j);
        return lambda$interToneGap$4;
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.MessageReplyHeader.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override
    public final void invoke(Object obj) {
        oq8 oq8Var = (oq8) obj;
        switch (this.a) {
            case 16:
                oq8Var.F(new a94(2, new RuntimeException("Player release timed out."), 1003));
                return;
            default:
                oq8Var.onRenderedFirstFrame();
                return;
        }
    }

    @Override
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        int i = n54.T2;
        return 0;
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }

    @Override
    public final boolean onRelease(EglThread eglThread) {
        boolean lambda$create$1;
        lambda$create$1 = EglThread.lambda$create$1(eglThread);
        return lambda$create$1;
    }

    @Override
    public final Object then(Task task) {
        int i;
        switch (this.a) {
            case 20:
                i = 403;
                break;
            default:
                i = -1;
                break;
        }
        return Integer.valueOf(i);
    }

    @Override
    public final void u(de deVar, int i) {
        deVar.dismiss();
    }

    public xu3(Object obj, byte b) {
        this.a = b;
    }
}
