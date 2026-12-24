package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import com.google.firebase.datatransport.TransportRegistrar;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TimestampAligner;
import org.webrtc.TurnCustomizer;
public final class w5c implements b06, NativeLifecycleLock.NativeDisposer, we, k9c, l9c, gc6, Vector.TLDeserializer, pqc, mv2, l45, um0 {
    public final byte a;

    public w5c(byte b) {
        this.a = b;
    }

    public static void e() {
        throw new IllegalStateException();
    }

    public static void g(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static void h(String str) {
        throw new IllegalStateException(str);
    }

    public static void i(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static void k(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static void m(Throwable th) {
        throw new RuntimeException(th);
    }

    public static void o() {
        throw new ClassCastException();
    }

    public static void p(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    @Override
    public final Object a(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            Bitmap E = Utilities.E(Math.max(bitmap.getWidth() / 90.0f, bitmap.getHeight() / 120.0f), bitmap);
            E.setHasAlpha(false);
            return E;
        }
        return null;
    }

    @Override
    public final void d(int i, View view) {
        inc incVar = (inc) view;
        ShapeDrawable shapeDrawable = incVar.m0;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(i);
            incVar.m0.invalidateSelf();
        }
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 11:
                return TLRPC.PollAnswer.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return Vector.Int.TLDeserialize(inputSerializedData, i, z);
            default:
                return Vector.Long.TLDeserialize(inputSerializedData, i, z);
        }
    }

    @Override
    public final void dispose(long j) {
        switch (this.a) {
            case 4:
                TimestampAligner.lambda$dispose$1(j);
                return;
            default:
                TurnCustomizer.lambda$dispose$0(j);
                return;
        }
    }

    @Override
    public final int f(View view) {
        ShapeDrawable shapeDrawable = ((inc) view).m0;
        if (shapeDrawable != null) {
            return shapeDrawable.getPaint().getColor();
        }
        return 0;
    }

    @Override
    public final void j(Exception exc) {
        tk4.g(exc, true);
    }

    @Override
    public final Object l(Object obj) {
        Integer num = (Integer) obj;
        int i = evc.W1;
        return 0;
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        if (!(imageReceiver.n0 instanceof cf4) && !(imageReceiver.W instanceof cf4) && !(imageReceiver.e0 instanceof cf4) && !(imageReceiver.q0 instanceof cf4)) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z4) {
            return;
        }
        imageReceiver.r1 = new ColorMatrixColorFilter(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    @Override
    public final Object w(rq2 rq2Var) {
        lqc lambda$getComponents$0;
        lqc lambda$getComponents$1;
        lqc lambda$getComponents$2;
        switch (this.a) {
            case 13:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(rq2Var);
                return lambda$getComponents$0;
            case 14:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(rq2Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(rq2Var);
                return lambda$getComponents$2;
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 5:
                efVar.dismiss();
                return;
            case 6:
                efVar.dismiss();
                return;
            default:
                efVar.dismiss();
                return;
        }
    }

    @Override
    public final void c(Exception exc) {
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }
}
