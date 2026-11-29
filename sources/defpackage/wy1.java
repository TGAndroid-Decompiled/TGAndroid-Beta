package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class wy1 implements TextWatcher {
    public final byte a;
    public boolean b;
    public final View c;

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
        View view = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) view;
                if (this.b && !chatActivityEnterView.G3 && chatActivityEnterView.H3 <= 0 && (ty1Var = chatActivityEnterView.F0) != null && ty1Var.hasFocus() && editable != null && !TextUtils.isEmpty(editable.toString().trim()) && (zv1Var = chatActivityEnterView.E3) != null && !zv1Var.x() && !chatActivityEnterView.k6 && chatActivityEnterView.l() != 0 && gd.b(chatActivityEnterView.R, chatActivityEnterView.l()) != null) {
                    hm.d3(new zo1(this, (byte) 15), 250L);
                    return;
                }
                return;
            case 1:
                ih6 ih6Var = (ih6) view;
                ImageView imageView = ih6Var.f;
                if (this.b) {
                    if (imageView.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        if (ih6Var.E) {
                            imageView.callOnClick();
                        }
                        hm.T3(imageView, true, 0.1f, true, true);
                        return;
                    } else if (imageView.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        hm.T3(imageView, false, 0.1f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 2:
                ew8 ew8Var = (ew8) view;
                if (!this.b && editable.length() > 12) {
                    this.b = true;
                    editable.delete(12, editable.length());
                    hm.z3(ew8Var);
                    try {
                        ew8Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    this.b = false;
                    return;
                }
                return;
            default:
                tob tobVar = (tob) view;
                rob robVar = tobVar.s0;
                if (this.b && tobVar.y0 > 0 && tobVar.z0 > 0 && !tobVar.B0 && robVar.getLayout() != null) {
                    int height = robVar.getLayout().getHeight();
                    float f = hm.q.y / 3.0f;
                    float f2 = height;
                    if (f2 > f && (j = Utilities.j((int) ((f / f2) * tobVar.getBaseFontSize()), tobVar.z0, tobVar.y0)) != tobVar.getBaseFontSize()) {
                        tobVar.setBaseFontSize(j);
                        Runnable runnable = tobVar.A0;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                }
                tobVar.t();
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
            case 2:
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

    public wy1(ih6 ih6Var, boolean z) {
        this.a = (byte) 1;
        this.c = ih6Var;
        this.b = z;
    }

    public wy1(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
    }
}
