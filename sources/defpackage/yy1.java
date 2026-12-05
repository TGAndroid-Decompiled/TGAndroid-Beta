package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class yy1 implements TextWatcher {
    public final byte a;
    public boolean b;
    public final View c;

    public yy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 0;
        this.c = chatActivityEnterView;
        this.b = true;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        vy1 vy1Var;
        bw1 bw1Var;
        int j;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) view;
                if (this.b && !chatActivityEnterView.G3 && chatActivityEnterView.H3 <= 0 && (vy1Var = chatActivityEnterView.F0) != null && vy1Var.hasFocus() && editable != null && !TextUtils.isEmpty(editable.toString().trim()) && (bw1Var = chatActivityEnterView.E3) != null && !bw1Var.y() && !chatActivityEnterView.l6 && chatActivityEnterView.l() != 0 && nc.b(chatActivityEnterView.R, chatActivityEnterView.l()) != null) {
                    pl.f3(new bp1(this, (byte) 15), 250L);
                    return;
                }
                return;
            case 1:
                vj6 vj6Var = (vj6) view;
                ImageView imageView = vj6Var.f;
                if (this.b) {
                    if (imageView.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        if (vj6Var.E) {
                            imageView.callOnClick();
                        }
                        pl.V3(imageView, true, 0.1f, true, true);
                        return;
                    } else if (imageView.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        pl.V3(imageView, false, 0.1f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 2:
                h09 h09Var = (h09) view;
                if (!this.b && editable.length() > 12) {
                    this.b = true;
                    editable.delete(12, editable.length());
                    pl.B3(h09Var);
                    try {
                        h09Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    this.b = false;
                    return;
                }
                return;
            default:
                dtb dtbVar = (dtb) view;
                btb btbVar = dtbVar.s0;
                if (this.b && dtbVar.y0 > 0 && dtbVar.z0 > 0 && !dtbVar.B0 && btbVar.getLayout() != null) {
                    int height = btbVar.getLayout().getHeight();
                    float f = pl.q.y / 3.0f;
                    float f2 = height;
                    if (f2 > f && (j = Utilities.j((int) ((f / f2) * dtbVar.getBaseFontSize()), dtbVar.z0, dtbVar.y0)) != dtbVar.getBaseFontSize()) {
                        dtbVar.setBaseFontSize(j);
                        Runnable runnable = dtbVar.A0;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                }
                dtbVar.t();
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

    public yy1(vj6 vj6Var, boolean z) {
        this.a = (byte) 1;
        this.c = vj6Var;
        this.b = z;
    }

    public yy1(View view, byte b) {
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
