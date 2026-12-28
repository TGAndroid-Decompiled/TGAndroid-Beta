package defpackage;

import android.graphics.drawable.ShapeDrawable;
import android.media.AudioRecordingConfiguration;
import android.view.View;
import com.google.firebase.datatransport.TransportRegistrar;
import java.io.InputStream;
import org.telegram.messenger.a;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TurnCustomizer;
public final class wte implements re, zje, ake, a66, Vector.TLDeserializer, q0f, ps2, NativeLifecycleLock.NativeDisposer, f05, dtf {
    public final byte a;

    public wte(byte b) {
        this.a = b;
    }

    public static AudioRecordingConfiguration d(Object obj) {
        return (AudioRecordingConfiguration) obj;
    }

    public static void g() {
        throw new ClassCastException();
    }

    public static void h(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static void i(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static void j(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static void l(Throwable th) {
        throw new RuntimeException(th);
    }

    public static void n(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    @Override
    public final InputStream a() {
        return a.b.getResources().openRawResource(2131623998);
    }

    @Override
    public final void b(int i, View view) {
        oxe oxeVar = (oxe) view;
        ShapeDrawable shapeDrawable = oxeVar.m0;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(i);
            oxeVar.m0.invalidateSelf();
        }
    }

    @Override
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 6:
                return TLRPC.PollAnswer.TLdeserialize(inputSerializedData, i, z);
            case 17:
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
    public final int f(View view) {
        ShapeDrawable shapeDrawable = ((oxe) view).m0;
        if (shapeDrawable != null) {
            return shapeDrawable.getPaint().getColor();
        }
        return 0;
    }

    @Override
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        int i = a5f.W1;
        return 0;
    }

    @Override
    public final void o(Exception exc) {
        tg4.g(exc, true);
    }

    @Override
    public final Object r0(un2 un2Var) {
        m0f lambda$getComponents$0;
        m0f lambda$getComponents$1;
        m0f lambda$getComponents$2;
        switch (this.a) {
            case 8:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(un2Var);
                return lambda$getComponents$0;
            case 9:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(un2Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(un2Var);
                return lambda$getComponents$2;
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 0:
                zeVar.dismiss();
                return;
            case 1:
                zeVar.dismiss();
                return;
            case 23:
                zeVar.dismiss();
                return;
            default:
                zeVar.dismiss();
                return;
        }
    }

    @Override
    public final void c(Exception exc) {
    }
}
