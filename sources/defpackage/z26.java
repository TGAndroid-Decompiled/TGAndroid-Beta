package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public abstract class z26 extends LinearLayout {
    public final vl5 a;
    public final avb b;
    public final avb c;
    public final mvb d;
    public final mvb e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public z26(Context context, TLRPC.Chat chat) {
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
        vl5 vl5Var = new vl5(context, 20);
        this.a = vl5Var;
        vl5Var.setText(hi6.M0(2131752260, null));
        ezb.h(cyb.X5, null, vl5Var);
        addView(vl5Var);
        avb avbVar = new avb(context, 20);
        this.b = avbVar;
        String M0 = hi6.M0(2131752259, null);
        boolean z3 = this.f;
        avbVar.f(M0, z3, z3);
        if (!chat.creator && ((tL_chatAdminRights2 = chat.admin_rights) == null || !tL_chatAdminRights2.ban_users)) {
            z = false;
        } else {
            z = true;
        }
        avbVar.setEnabled(z);
        avbVar.setOnClickListener(new View.OnClickListener(this) {
            public final z26 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                z26 z26Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = z26Var.f;
                        boolean z5 = !z4;
                        if (z26Var.b(z5, new y26(z26Var, z26Var.h, z4, (byte) 0))) {
                            z26Var.setJoinRequest(false);
                            z26Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = z26Var.h;
                        boolean z7 = !z6;
                        if (z26Var.a(z7, new x26(z26Var, z6, (byte) 0))) {
                            z26Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(avbVar);
        avb avbVar2 = new avb(context, 20);
        this.c = avbVar2;
        avbVar2.f(hi6.M0(2131752264, null), this.h, false);
        avbVar2.setPivotY(0.0f);
        if (!chat.creator && ((tL_chatAdminRights = chat.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
            z2 = false;
        } else {
            z2 = true;
        }
        avbVar2.setEnabled(z2);
        avbVar2.setOnClickListener(new View.OnClickListener(this) {
            public final z26 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                z26 z26Var = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = z26Var.f;
                        boolean z5 = !z4;
                        if (z26Var.b(z5, new y26(z26Var, z26Var.h, z4, (byte) 0))) {
                            z26Var.setJoinRequest(false);
                            z26Var.setJoinToSend(z5);
                            return;
                        }
                        return;
                    default:
                        boolean z6 = z26Var.h;
                        boolean z7 = !z6;
                        if (z26Var.a(z7, new x26(z26Var, z6, (byte) 0))) {
                            z26Var.setJoinRequest(z7);
                            return;
                        }
                        return;
                }
            }
        });
        addView(avbVar2);
        mvb mvbVar = new mvb(12, null, context);
        this.d = mvbVar;
        mvbVar.setText(hi6.M0(2131752258, null));
        addView(mvbVar);
        mvb mvbVar2 = new mvb(12, null, context);
        this.e = mvbVar2;
        mvbVar2.setText(hi6.M0(2131752263, null));
        addView(mvbVar2);
        boolean z4 = this.f;
        this.s = z4 ? 1.0f : 0.0f;
        avbVar2.setVisibility(z4 ? 0 : 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, x26 x26Var);

    public boolean b(boolean z, y26 y26Var) {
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
        avb avbVar = this.c;
        avbVar.setAlpha(f);
        float f2 = 1.0f - f;
        avbVar.setTranslationY((-bm.M(16.0f)) * f2);
        avbVar.setScaleY(1.0f - (0.1f * f2));
        if (avbVar.getMeasuredHeight() <= 0) {
            measuredHeight = bm.M(50.0f);
        } else {
            measuredHeight = avbVar.getMeasuredHeight();
        }
        mvb mvbVar = this.d;
        mvbVar.setAlpha(f2);
        float f3 = (-measuredHeight) * f2;
        mvbVar.setTranslationY(((-bm.M(4.0f)) * f) + f3);
        mvb mvbVar2 = this.e;
        mvbVar2.setAlpha(f);
        mvbVar2.setTranslationY((bm.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        mvb mvbVar = this.d;
        float alpha = mvbVar.getAlpha() * mvbVar.getHeight();
        mvb mvbVar2 = this.e;
        return (mvbVar2.getAlpha() * mvbVar2.getHeight()) + alpha;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        avb avbVar = this.b;
        if (avbVar.getVisibility() == 0) {
            int i6 = i3 - i;
            vl5 vl5Var = this.a;
            int measuredHeight = vl5Var.getMeasuredHeight();
            vl5Var.layout(0, 0, i6, measuredHeight);
            i5 = avbVar.getMeasuredHeight() + measuredHeight;
            avbVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        avb avbVar2 = this.c;
        int measuredHeight2 = avbVar2.getMeasuredHeight() + i5;
        avbVar2.layout(0, i5, i7, measuredHeight2);
        mvb mvbVar = this.d;
        mvbVar.layout(0, measuredHeight2, i7, mvbVar.getMeasuredHeight() + measuredHeight2);
        mvb mvbVar2 = this.e;
        mvbVar2.layout(0, measuredHeight2, i7, mvbVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        mvb mvbVar;
        mvb mvbVar2;
        float measuredHeight;
        vl5 vl5Var = this.a;
        int i3 = this.w;
        vl5Var.measure(i, i3);
        avb avbVar = this.b;
        avbVar.measure(i, i3);
        avb avbVar2 = this.c;
        avbVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (avbVar.getVisibility() == 0) {
            measuredHeight = (avbVar2.getMeasuredHeight() * this.s) + avbVar.getMeasuredHeight() + vl5Var.getMeasuredHeight();
        } else {
            measuredHeight = avbVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + bm.X1(this.s, mvbVar.getMeasuredHeight(), mvbVar2.getMeasuredHeight())), 1073741824));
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
        avb avbVar = this.b;
        avbVar.setChecked(z);
        avbVar.setDivider(this.f);
        boolean z2 = this.h;
        avb avbVar2 = this.c;
        avbVar2.setChecked(z2);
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
        this.r.setInterpolator(f73.f);
        this.r.addUpdateListener(new md4(this, (byte) 26));
        this.r.addListener(new px4(this, (byte) 16));
        avbVar2.setVisibility(0);
        this.r.start();
    }
}
