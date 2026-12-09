package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class y67 extends LinearLayout {
    public final lf0 a;
    public final ac b;
    public final TextView c;
    public final zc0 d;
    public final iwb e;
    public Drawable f;
    public boolean h;
    public boolean n;

    public y67(Context context, iwb iwbVar) {
        super(context);
        this.h = false;
        this.e = iwbVar;
        setOrientation(0);
        zc0 zc0Var = new zc0((iwb) null);
        this.d = zc0Var;
        zc0Var.s(bm.M(18.0f));
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setRoundRadius(bm.M(14.0f));
        addView(lf0Var, k1f.k(8.0f, 4.0f, 0.0f, 0.0f, 28, 28));
        ac acVar = new ac(context, (byte) 26);
        this.b = acVar;
        lxb.X(acVar, nwb.G6, iwbVar);
        acVar.setTextSize(1, 15.0f);
        acVar.setSingleLine(true);
        acVar.setGravity(3);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        acVar.setEllipsize(truncateAt);
        addView(acVar, k1f.t(-2, -2, 16, 12, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        lxb.X(textView, nwb.A6, iwbVar);
        textView.setTextSize(1, 15.0f);
        textView.setSingleLine(true);
        textView.setGravity(3);
        textView.setEllipsize(truncateAt);
        addView(textView, k1f.t(-2, -2, 16, 12, 0, 8, 0));
    }

    public final void a() {
        this.b.setPadding(0, 0, 0, 0);
        Drawable drawable = this.f;
        if (drawable != null) {
            if (drawable instanceof qm) {
                ((qm) drawable).o(this);
            }
            this.f = null;
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        super.dispatchDraw(canvas);
        Drawable drawable = this.f;
        if (drawable != null) {
            if (drawable instanceof qm) {
                f = 24.0f;
            } else {
                f = 20.0f;
            }
            int M = bm.M(f);
            if (this.f instanceof qm) {
                f2 = -2.0f;
            } else {
                f2 = 0.0f;
            }
            int M2 = bm.M(f2);
            Drawable drawable2 = this.f;
            ac acVar = this.b;
            drawable2.setBounds(acVar.getLeft() + M2, ((acVar.getBottom() + acVar.getTop()) - M) / 2, acVar.getLeft() + M2 + M, ((acVar.getBottom() + acVar.getTop()) + M) / 2);
            Drawable drawable3 = this.f;
            if (drawable3 instanceof qm) {
                ((qm) drawable3).p(System.currentTimeMillis());
            }
            this.f.draw(canvas);
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.b.invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n = true;
        Drawable drawable = this.f;
        if (drawable instanceof qm) {
            ((qm) drawable).b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = false;
        Drawable drawable = this.f;
        if (drawable instanceof qm) {
            ((qm) drawable).o(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.h) {
            canvas.drawLine(bm.M(52.0f), getHeight() - 1, getWidth() - bm.M(8.0f), getHeight() - 1, nwb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(36.0f), 1073741824));
    }

    public void setChat(TLRPC.Chat chat) {
        a();
        ac acVar = this.b;
        TextView textView = this.c;
        lf0 lf0Var = this.a;
        if (chat == null) {
            acVar.setText("");
            textView.setText("");
            lf0Var.setImageDrawable(null);
            return;
        }
        zc0 zc0Var = this.d;
        zc0Var.p(chat);
        TLRPC.ChatPhoto chatPhoto = chat.photo;
        if (chatPhoto != null && chatPhoto.photo_small != null) {
            lf0Var.g(chat, zc0Var);
        } else {
            lf0Var.setImageDrawable(zc0Var);
        }
        acVar.setText(chat.title);
        String K = we2.K(chat, false);
        if (K != null) {
            textView.setText("@".concat(K));
        } else {
            textView.setText("");
        }
        lf0Var.setVisibility(0);
        textView.setVisibility(0);
    }

    public void setDivider(boolean z) {
        if (z != this.h) {
            this.h = z;
            setWillNotDraw(!z);
            invalidate();
        }
    }

    public void setEmojiSuggestion(zx6 zx6Var) {
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        String str = zx6Var.a;
        if (str != null && str.startsWith("animated_")) {
            try {
                Drawable drawable = this.f;
                if (drawable instanceof qm) {
                    ((qm) drawable).o(this);
                    this.f = null;
                }
                qm m = qm.m(njc.t0, Long.parseLong(zx6Var.a.substring(9)), null, 0);
                this.f = m;
                if (this.n) {
                    m.b(this);
                }
            } catch (Exception unused) {
                this.f = dy3.g(zx6Var.a);
            }
        } else {
            this.f = dy3.g(zx6Var.a);
        }
        Drawable drawable2 = this.f;
        ac acVar = this.b;
        if (drawable2 == null) {
            acVar.setPadding(0, 0, 0, 0);
            StringBuilder sb = new StringBuilder();
            sb.append(zx6Var.a);
            sb.append(":  ");
            sb.append(zx6Var.b);
            acVar.setText(sb);
            return;
        }
        acVar.setPadding(bm.M(22.0f), 0, 0, 0);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(":  ");
        sb2.append(zx6Var.b);
        acVar.setText(sb2);
    }

    public void setIsDarkTheme(boolean z) {
        TextView textView = this.c;
        ac acVar = this.b;
        if (z) {
            lxb.q(acVar);
            lxb.q(textView);
            acVar.setTextColor(-1);
            textView.setTextColor(-4473925);
            return;
        }
        int i = nwb.G6;
        iwb iwbVar = this.e;
        lxb.X(acVar, i, iwbVar);
        lxb.X(textView, nwb.A6, iwbVar);
    }

    public void setText(String str) {
        a();
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        this.b.setText(str);
    }

    public void setUser(TLRPC.User user) {
        a();
        ac acVar = this.b;
        TextView textView = this.c;
        lf0 lf0Var = this.a;
        if (user == null) {
            acVar.setText("");
            textView.setText("");
            lf0Var.setImageDrawable(null);
            return;
        }
        zc0 zc0Var = this.d;
        zc0Var.q(user);
        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
            lf0Var.g(user, zc0Var);
        } else {
            lf0Var.setImageDrawable(zc0Var);
        }
        acVar.setText(bkc.r(user));
        if (bkc.p(user) != null) {
            textView.setText("@" + bkc.p(user));
        } else {
            textView.setText("");
        }
        lf0Var.setVisibility(0);
        textView.setVisibility(0);
    }
}
