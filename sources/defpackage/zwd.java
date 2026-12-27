package defpackage;

import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import com.google.firebase.datatransport.TransportRegistrar;
import java.io.InputStream;
import org.telegram.messenger.a;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TimestampAligner;
import org.webrtc.TurnCustomizer;
public final class zwd implements NativeLifecycleLock.NativeDisposer, ve, nsd, osd, yb6, Vector.TLDeserializer, t9e, ev2, g45, s2f {
    public final byte a;

    public zwd(byte b) {
        this.a = b;
    }

    public static void f() {
        throw new ClassCastException();
    }

    public static void g(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static void h(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static void i(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static void j(Throwable th) {
        throw new RuntimeException(th);
    }

    public static void m(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    @Override
    public final InputStream a() {
        return a.b.getResources().openRawResource(2131623998);
    }

    @Override
    public final void d(int i, View view) {
        m6e m6eVar = (m6e) view;
        ShapeDrawable shapeDrawable = m6eVar.m0;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(i);
            m6eVar.m0.invalidateSelf();
        }
    }

    @Override
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 7:
                return TLRPC.PollAnswer.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return Vector.Int.TLDeserialize(inputSerializedData, i, z);
            default:
                return Vector.Long.TLDeserialize(inputSerializedData, i, z);
        }
    }

    @Override
    public final void dispose(long j) {
        switch (this.a) {
            case 0:
                TimestampAligner.lambda$dispose$1(j);
                return;
            default:
                TurnCustomizer.lambda$dispose$0(j);
                return;
        }
    }

    @Override
    public final int e(View view) {
        ShapeDrawable shapeDrawable = ((m6e) view).m0;
        if (shapeDrawable != null) {
            return shapeDrawable.getPaint().getColor();
        }
        return 0;
    }

    @Override
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        int i = iee.W1;
        return 0;
    }

    @Override
    public final void n(Exception exc) {
        mk4.g(exc, true);
    }

    @Override
    public final void o(df dfVar, int i) {
        switch (this.a) {
            case 1:
                dfVar.dismiss();
                return;
            case 2:
                dfVar.dismiss();
                return;
            case 24:
                dfVar.dismiss();
                return;
            default:
                dfVar.dismiss();
                return;
        }
    }

    @Override
    public final Object x(jq2 jq2Var) {
        p9e lambda$getComponents$0;
        p9e lambda$getComponents$1;
        p9e lambda$getComponents$2;
        switch (this.a) {
            case 9:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(jq2Var);
                return lambda$getComponents$0;
            case 10:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(jq2Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(jq2Var);
                return lambda$getComponents$2;
        }
    }

    @Override
    public final void c(Exception exc) {
    }
}
