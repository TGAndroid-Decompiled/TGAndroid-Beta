package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.Continuation;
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
public final class wu3 implements NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, EglThread.ReleaseMonitor, sw4, gz4, Vector.TLDeserializer, idc, et2, ue6, ve6, vd, Continuation {
    public final byte a;

    public wu3(byte b) {
        this.a = b;
    }

    public static void c(Object obj, String str) {
        throw new IOException(str + obj);
    }

    public static void d(String str) {
        throw new IOException(str);
    }

    public static void f(String str, Throwable th) {
        throw new IllegalStateException(str, th);
    }

    public static void g(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    @Override
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 12:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 13:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 14:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            default:
                a96 a96Var = ExecutorsRegistrar.a;
                return uic.a;
        }
    }

    @Override
    public final e41 a(m41 m41Var) {
        return m41Var.k(false);
    }

    @Override
    public final Object apply(Object obj) {
        cja cjaVar = (cja) obj;
        String u = dja.b.u(cjaVar);
        u.getClass();
        cjaVar.getClass();
        Log.d("FirebaseSessions", "Session Event Type: SESSION_START");
        byte[] bytes = u.getBytes(wl1.a);
        bytes.getClass();
        return bytes;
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
    public final void e(Object obj, io4 io4Var) {
        ((yo8) obj).d(new xo8(io4Var));
    }

    @Override
    public final void invoke(Object obj) {
        yo8 yo8Var = (yo8) obj;
        switch (this.a) {
            case 17:
                yo8Var.F(new d94(2, new RuntimeException("Player release timed out."), 1003));
                return;
            default:
                yo8Var.onRenderedFirstFrame();
                return;
        }
    }

    @Override
    public final Object n(Object obj) {
        Integer num = (Integer) obj;
        int i = p54.U2;
        return 0;
    }

    @Override
    public final void o(de deVar, int i) {
        deVar.dismiss();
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
            case 21:
                i = 403;
                break;
            default:
                i = -1;
                break;
        }
        return Integer.valueOf(i);
    }

    public wu3(Object obj, byte b) {
        this.a = b;
    }
}
