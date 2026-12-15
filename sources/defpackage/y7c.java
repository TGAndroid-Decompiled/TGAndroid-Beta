package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class y7c extends LinearLayout implements vxb {
    public final yxb a;
    public final mf0 b;
    public final fd6 c;
    public final fd6 d;
    public int e;
    public int f;

    public y7c(Context context, yxb yxbVar) {
        super(context);
        this.e = 90;
        this.a = yxbVar;
        setOrientation(1);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.getImageReceiver().N(1);
        mf0Var.getImageReceiver().M(1);
        mf0Var.setOnClickListener(new mra(this, (byte) 25));
        addView(mf0Var, h3f.t(90, 90, 17, 0, 9, 0, 9));
        fd6 fd6Var = new fd6(context, null);
        this.c = fd6Var;
        fd6Var.setTextSize(1, 20.0f);
        fd6Var.setGravity(17);
        fd6Var.setTypeface(bm.o());
        fd6Var.setTextAlignment(4);
        addView(fd6Var, h3f.t(-1, -2, 17, 48, 0, 48, 10));
        fd6 fd6Var2 = new fd6(context, null);
        this.d = fd6Var2;
        fd6Var2.setTextSize(1, 14.0f);
        fd6Var2.setGravity(17);
        fd6Var2.setTextAlignment(4);
        addView(fd6Var2, h3f.t(-1, -2, 17, 48, 0, 48, 17));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2) {
        fd6 fd6Var = this.c;
        fd6Var.setText(charSequence);
        fd6Var.setVisibility(0);
        fd6 fd6Var2 = this.d;
        fd6Var2.setText(charSequence2);
        fd6Var2.setMaxWidth(um5.a(charSequence2, fd6Var2.getPaint()));
        fd6Var2.requestLayout();
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.Rc));
        hashSet.add(Integer.valueOf(cyb.v6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setEmoji(int i) {
        if (this.f != i) {
            this.f = i;
            db9 db9Var = new db9(i, bm.M(90.0f), bm.M(90.0f));
            mf0 mf0Var = this.b;
            mf0Var.setImageDrawable(db9Var);
            mf0Var.getImageReceiver().M(2);
        }
    }

    public void setEmojiSize(int i) {
        if (this.e != i) {
            this.e = i;
            updateColors();
        }
    }

    public void setEmojiStatic(int i) {
        if (this.f != i) {
            mf0 mf0Var = this.b;
            mf0Var.c();
            this.f = i;
            mf0Var.setImageResource(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.c.setVisibility(8);
        fd6 fd6Var = this.d;
        fd6Var.setText(charSequence);
        fd6Var.setMaxWidth(um5.a(charSequence, fd6Var.getPaint()));
        fd6Var.requestLayout();
        updateColors();
    }

    @Override
    public final void updateColors() {
        int i;
        int i2 = cyb.A6;
        yxb yxbVar = this.a;
        int u0 = cyb.u0(i2, yxbVar);
        fd6 fd6Var = this.c;
        fd6Var.setTextColor(u0);
        int i3 = cyb.Rc;
        fd6Var.setLinkTextColor(cyb.u0(i3, yxbVar));
        if (fd6Var.getVisibility() != 0) {
            i2 = cyb.v6;
        }
        int u02 = cyb.u0(i2, yxbVar);
        fd6 fd6Var2 = this.d;
        fd6Var2.setTextColor(u02);
        fd6Var2.setLinkTextColor(cyb.u0(i3, yxbVar));
        int i4 = this.e;
        if (fd6Var.getVisibility() == 0) {
            i = 0;
        } else {
            i = 9;
        }
        this.b.setLayoutParams(h3f.t(i4, i4, 17, 0, i, 0, 9));
    }
}
