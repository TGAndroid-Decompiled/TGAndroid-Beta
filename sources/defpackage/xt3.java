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
public final class xt3 implements NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, EglThread.ReleaseMonitor, jv4, wx4, Vector.TLDeserializer, w8c, js2, zb6, ac6, md, Continuation {
    public final byte a;

    public xt3(byte b) {
        this.a = b;
    }

    public static void d(Object obj, String str) {
        throw new IOException(str + obj);
    }

    public static void e(String str) {
        throw new IOException(str);
    }

    public static void f(String str, Throwable th) {
        throw new IllegalStateException(str, th);
    }

    public static void g(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    @Override
    public final Object X(rn2 rn2Var) {
        switch (this.a) {
            case 12:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 13:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 14:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            default:
                f66 f66Var = ExecutorsRegistrar.a;
                return mec.a;
        }
    }

    @Override
    public final t31 a(b41 b41Var) {
        return b41Var.k(false);
    }

    @Override
    public final Object apply(Object obj) {
        hfa hfaVar = (hfa) obj;
        String P = ifa.b.P(hfaVar);
        P.getClass();
        hfaVar.getClass();
        Log.d("FirebaseSessions", "Session Event Type: SESSION_START");
        byte[] bytes = P.getBytes(ll1.a);
        bytes.getClass();
        return bytes;
    }

    @Override
    public final void b(Object obj, dn4 dn4Var) {
        ((hl8) obj).c(new gl8(dn4Var));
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
        hl8 hl8Var = (hl8) obj;
        switch (this.a) {
            case 17:
                hl8Var.F(new f84(2, new RuntimeException("Player release timed out."), 1003));
                return;
            default:
                hl8Var.onRenderedFirstFrame();
                return;
        }
    }

    @Override
    public final Object j(Object obj) {
        Integer num = (Integer) obj;
        int i = r44.U2;
        return 0;
    }

    @Override
    public final void n(pd pdVar, int i) {
        pdVar.dismiss();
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

    public xt3(Object obj, byte b) {
        this.a = b;
    }
}
