package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class xy1 implements TextWatcher {
    public final byte a;
    public boolean b;
    public final ViewGroup c;

    public xy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 0;
        this.c = chatActivityEnterView;
        this.b = true;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        uy1 uy1Var;
        yv1 yv1Var;
        int j;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) viewGroup;
                if (this.b && !chatActivityEnterView.J3 && chatActivityEnterView.K3 <= 0 && (uy1Var = chatActivityEnterView.I0) != null && uy1Var.hasFocus() && editable != null && !TextUtils.isEmpty(editable.toString().trim()) && (yv1Var = chatActivityEnterView.H3) != null && !yv1Var.C() && !chatActivityEnterView.n6 && chatActivityEnterView.n() != 0 && od.b(chatActivityEnterView.U, chatActivityEnterView.n()) != null) {
                    nm.i3(new ep1(this, (byte) 16), 250L);
                    return;
                }
                return;
            case 1:
                gm6 gm6Var = (gm6) viewGroup;
                ImageView imageView = gm6Var.f;
                if (this.b) {
                    if (imageView.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        if (gm6Var.H) {
                            imageView.callOnClick();
                        }
                        nm.Y3(imageView, true, 0.1f, true, true);
                        return;
                    } else if (imageView.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        nm.Y3(imageView, false, 0.1f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                tge tgeVar = (tge) viewGroup;
                rge rgeVar = tgeVar.v0;
                if (this.b && tgeVar.B0 > 0 && tgeVar.C0 > 0 && !tgeVar.E0 && rgeVar.getLayout() != null) {
                    int height = rgeVar.getLayout().getHeight();
                    float f = nm.q.y / 3.0f;
                    float f2 = height;
                    if (f2 > f && (j = Utilities.j((int) ((f / f2) * tgeVar.getBaseFontSize()), tgeVar.C0, tgeVar.B0)) != tgeVar.getBaseFontSize()) {
                        tgeVar.setBaseFontSize(j);
                        Runnable runnable = tgeVar.D0;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                }
                tgeVar.t();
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

    public xy1(gm6 gm6Var, boolean z) {
        this.a = (byte) 1;
        this.c = gm6Var;
        this.b = z;
    }

    public xy1(tge tgeVar) {
        this.a = (byte) 2;
        this.c = tgeVar;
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
