package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class wy1 implements TextWatcher {
    public final byte a;
    public boolean b;
    public final ViewGroup c;

    public wy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 0;
        this.c = chatActivityEnterView;
        this.b = true;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        ty1 ty1Var;
        zv1 zv1Var;
        int j;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) viewGroup;
                if (this.b && !chatActivityEnterView.G3 && chatActivityEnterView.H3 <= 0 && (ty1Var = chatActivityEnterView.F0) != null && ty1Var.hasFocus() && editable != null && !TextUtils.isEmpty(editable.toString().trim()) && (zv1Var = chatActivityEnterView.E3) != null && !zv1Var.z() && !chatActivityEnterView.k6 && chatActivityEnterView.m() != 0 && qc.b(chatActivityEnterView.R, chatActivityEnterView.m()) != null) {
                    bm.h3(new ep1(this, (byte) 15), 250L);
                    return;
                }
                return;
            case 1:
                sm6 sm6Var = (sm6) viewGroup;
                ImageView imageView = sm6Var.f;
                if (this.b) {
                    if (imageView.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        if (sm6Var.E) {
                            imageView.callOnClick();
                        }
                        bm.X3(imageView, true, 0.1f, true, true);
                        return;
                    } else if (imageView.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        bm.X3(imageView, false, 0.1f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                hyb hybVar = (hyb) viewGroup;
                fyb fybVar = hybVar.s0;
                if (this.b && hybVar.y0 > 0 && hybVar.z0 > 0 && !hybVar.B0 && fybVar.getLayout() != null) {
                    int height = fybVar.getLayout().getHeight();
                    float f = bm.q.y / 3.0f;
                    float f2 = height;
                    if (f2 > f && (j = Utilities.j((int) ((f / f2) * hybVar.getBaseFontSize()), hybVar.z0, hybVar.y0)) != hybVar.getBaseFontSize()) {
                        hybVar.setBaseFontSize(j);
                        Runnable runnable = hybVar.A0;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                }
                hybVar.t();
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        boolean z = false;
        switch (this.a) {
            case 0:
                if (charSequence == null || TextUtils.isEmpty(charSequence.toString().trim())) {
                    z = true;
                }
                this.b = z;
                return;
            case 1:
                return;
            default:
                if (i3 > 3) {
                    z = true;
                }
                this.b = z;
                return;
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    public wy1(sm6 sm6Var, boolean z) {
        this.a = (byte) 1;
        this.c = sm6Var;
        this.b = z;
    }

    public wy1(hyb hybVar) {
        this.a = (byte) 2;
        this.c = hybVar;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
