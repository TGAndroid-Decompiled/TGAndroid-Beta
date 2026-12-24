package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class z02 implements TextWatcher {
    public final byte a;
    public boolean b;
    public final ViewGroup c;

    public z02(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 0;
        this.c = chatActivityEnterView;
        this.b = true;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        w02 w02Var;
        yx1 yx1Var;
        int j;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) viewGroup;
                if (this.b && !chatActivityEnterView.J3 && chatActivityEnterView.K3 <= 0 && (w02Var = chatActivityEnterView.I0) != null && w02Var.hasFocus() && editable != null && !TextUtils.isEmpty(editable.toString().trim()) && (yx1Var = chatActivityEnterView.H3) != null && !yx1Var.B() && !chatActivityEnterView.n6 && chatActivityEnterView.n() != 0 && sd.b(chatActivityEnterView.U, chatActivityEnterView.n()) != null) {
                    cn.h3(new zq1(this, (byte) 16), 250L);
                    return;
                }
                return;
            case 1:
                us6 us6Var = (us6) viewGroup;
                ImageView imageView = us6Var.f;
                if (this.b) {
                    if (imageView.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        if (us6Var.H) {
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
                d6c d6cVar = (d6c) viewGroup;
                b6c b6cVar = d6cVar.v0;
                if (this.b && d6cVar.B0 > 0 && d6cVar.C0 > 0 && !d6cVar.E0 && b6cVar.getLayout() != null) {
                    int height = b6cVar.getLayout().getHeight();
                    float f = cn.q.y / 3.0f;
                    float f2 = height;
                    if (f2 > f && (j = Utilities.j((int) ((f / f2) * d6cVar.getBaseFontSize()), d6cVar.C0, d6cVar.B0)) != d6cVar.getBaseFontSize()) {
                        d6cVar.setBaseFontSize(j);
                        Runnable runnable = d6cVar.D0;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                }
                d6cVar.t();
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

    public z02(us6 us6Var, boolean z) {
        this.a = (byte) 1;
        this.c = us6Var;
        this.b = z;
    }

    public z02(d6c d6cVar) {
        this.a = (byte) 2;
        this.c = d6cVar;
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
