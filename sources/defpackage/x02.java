package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class x02 implements TextWatcher {
    public final byte a;
    public boolean b;
    public final ViewGroup c;

    public x02(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 0;
        this.c = chatActivityEnterView;
        this.b = true;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        u02 u02Var;
        wx1 wx1Var;
        int j;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) viewGroup;
                if (this.b && !chatActivityEnterView.J3 && chatActivityEnterView.K3 <= 0 && (u02Var = chatActivityEnterView.I0) != null && u02Var.hasFocus() && editable != null && !TextUtils.isEmpty(editable.toString().trim()) && (wx1Var = chatActivityEnterView.H3) != null && !wx1Var.B() && !chatActivityEnterView.n6 && chatActivityEnterView.n() != 0 && sd.b(chatActivityEnterView.U, chatActivityEnterView.n()) != null) {
                    cn.h3(new xq1(this, (byte) 16), 250L);
                    return;
                }
                return;
            case 1:
                ss6 ss6Var = (ss6) viewGroup;
                ImageView imageView = ss6Var.f;
                if (this.b) {
                    if (imageView.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        if (ss6Var.H) {
                            imageView.callOnClick();
                        }
                        cn.X3(imageView, true, 0.1f, true, true);
                        return;
                    } else if (imageView.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        cn.X3(imageView, false, 0.1f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                w4c w4cVar = (w4c) viewGroup;
                u4c u4cVar = w4cVar.v0;
                if (this.b && w4cVar.B0 > 0 && w4cVar.C0 > 0 && !w4cVar.E0 && u4cVar.getLayout() != null) {
                    int height = u4cVar.getLayout().getHeight();
                    float f = cn.q.y / 3.0f;
                    float f2 = height;
                    if (f2 > f && (j = Utilities.j((int) ((f / f2) * w4cVar.getBaseFontSize()), w4cVar.C0, w4cVar.B0)) != w4cVar.getBaseFontSize()) {
                        w4cVar.setBaseFontSize(j);
                        Runnable runnable = w4cVar.D0;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                }
                w4cVar.t();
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

    public x02(ss6 ss6Var, boolean z) {
        this.a = (byte) 1;
        this.c = ss6Var;
        this.b = z;
    }

    public x02(w4c w4cVar) {
        this.a = (byte) 2;
        this.c = w4cVar;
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
