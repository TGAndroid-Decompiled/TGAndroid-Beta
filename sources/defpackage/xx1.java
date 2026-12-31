package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class xx1 implements TextWatcher {
    public final byte a;
    public boolean b;
    public final ViewGroup c;

    public xx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 0;
        this.c = chatActivityEnterView;
        this.b = true;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        ux1 ux1Var;
        wu1 wu1Var;
        int j;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) viewGroup;
                if (this.b && !chatActivityEnterView.J3 && chatActivityEnterView.K3 <= 0 && (ux1Var = chatActivityEnterView.I0) != null && ux1Var.hasFocus() && editable != null && !TextUtils.isEmpty(editable.toString().trim()) && (wu1Var = chatActivityEnterView.H3) != null && !wu1Var.B() && !chatActivityEnterView.n6 && chatActivityEnterView.n() != 0 && qd.b(chatActivityEnterView.U, chatActivityEnterView.n()) != null) {
                    pm.i3(new ro1(this, (byte) 16), 250L);
                    return;
                }
                return;
            case 1:
                jj6 jj6Var = (jj6) viewGroup;
                ImageView imageView = jj6Var.f;
                if (this.b) {
                    if (imageView.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        if (jj6Var.H) {
                            imageView.callOnClick();
                        }
                        pm.Y3(imageView, true, 0.1f, true, true);
                        return;
                    } else if (imageView.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        pm.Y3(imageView, false, 0.1f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                rse rseVar = (rse) viewGroup;
                pse pseVar = rseVar.v0;
                if (this.b && rseVar.B0 > 0 && rseVar.C0 > 0 && !rseVar.E0 && pseVar.getLayout() != null) {
                    int height = pseVar.getLayout().getHeight();
                    float f = pm.q.y / 3.0f;
                    float f2 = height;
                    if (f2 > f && (j = Utilities.j((int) ((f / f2) * rseVar.getBaseFontSize()), rseVar.C0, rseVar.B0)) != rseVar.getBaseFontSize()) {
                        rseVar.setBaseFontSize(j);
                        Runnable runnable = rseVar.D0;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                }
                rseVar.t();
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

    public xx1(jj6 jj6Var, boolean z) {
        this.a = (byte) 1;
        this.c = jj6Var;
        this.b = z;
    }

    public xx1(rse rseVar) {
        this.a = (byte) 2;
        this.c = rseVar;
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
