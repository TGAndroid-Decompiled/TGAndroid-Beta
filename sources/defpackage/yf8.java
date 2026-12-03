package defpackage;

import android.graphics.RectF;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.Map;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ProfileActivity;
public final class yf8 implements md, jic, qsa, OnCompleteListener, qf3, oic, vx4, Vector.TLDeserializer, NativeInstance.AudioLevelsCallback, ha4 {
    public final byte a;

    public yf8(byte b) {
        this.a = b;
    }

    public static void d() {
        throw new IllegalArgumentException();
    }

    public static void h(Object obj, Object obj2, String str) {
        throw new RuntimeException(str + obj + obj2);
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_iv.RichText.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final Boolean e(bec becVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override
    public final ea4[] f(Uri uri, Map map) {
        return new ea4[]{new he3()};
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return e5b.b1(false, of6.H(',', "Stars", num2.intValue()), 0.66f, null);
        }
        return of6.E(num2.intValue(), ',');
    }

    @Override
    public final void i(e29 e29Var) {
        e29Var.get().getClass();
        throw new ClassCastException();
    }

    @Override
    public final Object j(Object obj) {
        Integer num = (Integer) obj;
        int i = wi9.b2;
        return 0;
    }

    @Override
    public final void k(int i) {
        lka.W0 = i;
        lka.x();
    }

    @Override
    public final void n(pd pdVar, int i) {
        switch (this.a) {
            case 0:
                pdVar.dismiss();
                return;
            case 1:
                pdVar.dismiss();
                return;
            case 2:
            case 3:
            case 6:
            default:
                pdVar.dismiss();
                return;
            case 4:
                RectF rectF = ProfileActivity.Z6;
                pdVar.dismiss();
                return;
            case 5:
                pdVar.dismiss();
                return;
            case 7:
                pdVar.dismiss();
                return;
        }
    }

    @Override
    public final void onComplete(Task task) {
        lka.i = SystemClock.elapsedRealtime();
        if (!task.isSuccessful()) {
            if (d21.a) {
                ue4.b("Failed to get regid");
            }
            lka.g = "__FIREBASE_FAILED__";
            PushListenerController.sendRegistrationToServer(2, null);
            return;
        }
        String str = (String) task.getResult();
        if (!TextUtils.isEmpty(str)) {
            PushListenerController.sendRegistrationToServer(2, str);
        }
    }

    public yf8(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void p() {
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
    }
}
