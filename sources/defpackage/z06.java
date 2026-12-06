package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public abstract class z06 extends LinearLayout {
    public final vj5 a;
    public final osb b;
    public final osb c;
    public final atb d;
    public final atb e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public z06(Context context, TLRPC.Chat chat) {
        super(context);
        boolean z;
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.w = -2146483649;
        this.n = chat;
        this.f = chat.join_to_send;
        this.h = chat.join_request;
        setOrientation(1);
        vj5 vj5Var = new vj5(context, 20);
        this.a = vj5Var;
        vj5Var.setText(fg6.M0(2131752259, null));
        qwb.h(svb.d6, null, vj5Var);
        addView(vj5Var);
        osb osbVar = new osb(context, 20);
        this.b = osbVar;
        String M0 = fg6.M0(2131752258, null);
        boolean z3 = this.f;
        osbVar.f(M0, z3, z3);
        if (!chat.creator && ((tL_chatAdminRights2 = chat.admin_rights) == null || !tL_chatAdminRights2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        osbVar.setEnabled(z);
        osbVar.setOnClickListener(new View.OnClickListener(this) {
            public final z06 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                z06 z06Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = z06Var.f;
                        boolean z5 = !z4;
                        if (z06Var.b(z5, new y06(z06Var, z06Var.h, z4, (byte) 0))) {
                            z06Var.setJoinRequest(false);
                            z06Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = z06Var.h;
                        boolean z7 = !z6;
                        if (z06Var.a(z7, new x06(z06Var, z6, (byte) 0))) {
                            z06Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(osbVar);
        osb osbVar2 = new osb(context, 20);
        this.c = osbVar2;
        osbVar2.f(fg6.M0(2131752263, null), this.h, false);
        osbVar2.setPivotY(0.0f);
        if (!chat.creator && ((tL_chatAdminRights = chat.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
            z2 = false;
        } else {
            z2 = true;
        }
        osbVar2.setEnabled(z2);
        osbVar2.setOnClickListener(new View.OnClickListener(this) {
            public final z06 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                z06 z06Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = z06Var.f;
                        boolean z5 = !z4;
                        if (z06Var.b(z5, new y06(z06Var, z06Var.h, z4, (byte) 0))) {
                            z06Var.setJoinRequest(false);
                            z06Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = z06Var.h;
                        boolean z7 = !z6;
                        if (z06Var.a(z7, new x06(z06Var, z6, (byte) 0))) {
                            z06Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(osbVar2);
        atb atbVar = new atb(12, null, context);
        this.d = atbVar;
        atbVar.setText(fg6.M0(2131752257, null));
        addView(atbVar);
        atb atbVar2 = new atb(12, null, context);
        this.e = atbVar2;
        atbVar2.setText(fg6.M0(2131752262, null));
        addView(atbVar2);
        boolean z4 = this.f;
        this.s = z4 ? 1.0f : 0.0f;
        osbVar2.setVisibility(z4 ? 0 : 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, x06 x06Var);

    public boolean b(boolean z, y06 y06Var) {
        return true;
    }

    public final void c(boolean z) {
        int i;
        int i2 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.a.setVisibility(i);
        if (z) {
            i2 = 0;
        }
        this.b.setVisibility(i2);
        if (!z) {
            this.f = true;
            this.c.setVisibility(0);
            d(1.0f);
        }
        requestLayout();
    }

    public final void d(float f) {
        int measuredHeight;
        this.s = f;
        osb osbVar = this.c;
        osbVar.setAlpha(f);
        float f2 = 1.0f - f;
        osbVar.setTranslationY((-ul.M(16.0f)) * f2);
        osbVar.setScaleY(1.0f - (0.1f * f2));
        if (osbVar.getMeasuredHeight() <= 0) {
            measuredHeight = ul.M(50.0f);
        } else {
            measuredHeight = osbVar.getMeasuredHeight();
        }
        atb atbVar = this.d;
        atbVar.setAlpha(f2);
        float f3 = (-measuredHeight) * f2;
        atbVar.setTranslationY(((-ul.M(4.0f)) * f) + f3);
        atb atbVar2 = this.e;
        atbVar2.setAlpha(f);
        atbVar2.setTranslationY((ul.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        atb atbVar = this.d;
        float alpha = atbVar.getAlpha() * atbVar.getHeight();
        atb atbVar2 = this.e;
        return (atbVar2.getAlpha() * atbVar2.getHeight()) + alpha;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        osb osbVar = this.b;
        if (osbVar.getVisibility() == 0) {
            int i6 = i3 - i;
            vj5 vj5Var = this.a;
            int measuredHeight = vj5Var.getMeasuredHeight();
            vj5Var.layout(0, 0, i6, measuredHeight);
            i5 = osbVar.getMeasuredHeight() + measuredHeight;
            osbVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        osb osbVar2 = this.c;
        int measuredHeight2 = osbVar2.getMeasuredHeight() + i5;
        osbVar2.layout(0, i5, i7, measuredHeight2);
        atb atbVar = this.d;
        atbVar.layout(0, measuredHeight2, i7, atbVar.getMeasuredHeight() + measuredHeight2);
        atb atbVar2 = this.e;
        atbVar2.layout(0, measuredHeight2, i7, atbVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        atb atbVar;
        atb atbVar2;
        float measuredHeight;
        vj5 vj5Var = this.a;
        int i3 = this.w;
        vj5Var.measure(i, i3);
        osb osbVar = this.b;
        osbVar.measure(i, i3);
        osb osbVar2 = this.c;
        osbVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (osbVar.getVisibility() == 0) {
            measuredHeight = (osbVar2.getMeasuredHeight() * this.s) + osbVar.getMeasuredHeight() + vj5Var.getMeasuredHeight();
        } else {
            measuredHeight = osbVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + ul.W1(this.s, atbVar.getMeasuredHeight(), atbVar2.getMeasuredHeight())), 1073741824));
    }

    public void setChat(TLRPC.Chat chat) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.n = chat;
        boolean z2 = true;
        if (!chat.creator && ((tL_chatAdminRights2 = chat.admin_rights) == null || !tL_chatAdminRights2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        this.b.setEnabled(z);
        TLRPC.Chat chat2 = this.n;
        if (!chat2.creator && ((tL_chatAdminRights = chat2.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
            z2 = false;
        }
        this.c.setEnabled(z2);
    }

    public void setJoinRequest(boolean z) {
        this.h = z;
        this.c.setChecked(z);
    }

    public void setJoinToSend(boolean z) {
        float f;
        this.f = z;
        osb osbVar = this.b;
        osbVar.setChecked(z);
        osbVar.setDivider(this.f);
        boolean z2 = this.h;
        osb osbVar2 = this.c;
        osbVar2.setChecked(z2);
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.s;
        if (this.f) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.r = ofFloat;
        ofFloat.setDuration(200L);
        this.r.setInterpolator(n63.f);
        this.r.addUpdateListener(new dc4(this, (byte) 24));
        this.r.addListener(new xw4(this, (byte) 13));
        osbVar2.setVisibility(0);
        this.r.start();
    }
}
