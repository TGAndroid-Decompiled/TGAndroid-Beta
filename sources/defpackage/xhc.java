package defpackage;

import android.media.AudioRecordingConfiguration;
import com.google.firebase.datatransport.TransportRegistrar;
import java.io.InputStream;
import org.telegram.messenger.a;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TurnCustomizer;
public final class xhc implements Vector.TLDeserializer, jic, ct2, NativeLifecycleLock.NativeDisposer, kz4, vd, v9d {
    public final byte a;

    public xhc(byte b) {
        this.a = b;
    }

    public static AudioRecordingConfiguration b(Object obj) {
        return (AudioRecordingConfiguration) obj;
    }

    public static void e() {
        throw new ClassCastException();
    }

    public static void f(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static void g(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static void h(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static void i(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static void l(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    @Override
    public final Object K(ko2 ko2Var) {
        fic lambda$getComponents$0;
        fic lambda$getComponents$1;
        fic lambda$getComponents$2;
        switch (this.a) {
            case 2:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(ko2Var);
                return lambda$getComponents$0;
            case 3:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(ko2Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(ko2Var);
                return lambda$getComponents$2;
        }
    }

    @Override
    public final InputStream a() {
        return a.b.getResources().openRawResource(2131623998);
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 0:
                return TLRPC.PollAnswer.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return Vector.Int.TLDeserialize(inputSerializedData, i, z);
            default:
                return Vector.Long.TLDeserialize(inputSerializedData, i, z);
        }
    }

    @Override
    public final void dispose(long j) {
        TurnCustomizer.lambda$dispose$0(j);
    }

    @Override
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        int i = wmc.T1;
        return 0;
    }

    @Override
    public final void u(de deVar, int i) {
        switch (this.a) {
            case 17:
                deVar.dismiss();
                return;
            default:
                deVar.dismiss();
                return;
        }
    }

    @Override
    public final void c(Exception exc) {
    }
}
