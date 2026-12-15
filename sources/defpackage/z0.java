package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
public final class z0 extends FrameLayout implements vxb {
    public final int a;
    public final yxb b;
    public int c;
    public boolean d;
    public TL_aicompose.AiComposeTone e;
    public boolean f;
    public final mf0 h;
    public final TextView n;
    public float r;

    public z0(int i, yxb yxbVar, Context context) {
        super(context);
        this.d = true;
        this.a = i;
        this.b = yxbVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        addView(linearLayout, h3f.d(-2, -2.0f, 17, 0.0f, 2.0f, 0.0f, 2.0f));
        mf0 mf0Var = new mf0(context);
        this.h = mf0Var;
        rv7.i(mf0Var);
        linearLayout.addView(mf0Var, h3f.t(24, 24, 49, 0, 4, 0, 0));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        textView.setSingleLine();
        linearLayout.addView(textView, h3f.t(-2, -2, 49, 0, 2, 0, 0));
        r9f.b(this, 0.05f, 1.5f);
        b(true, 0.0f);
    }

    public final void a(String str, CharSequence charSequence, Long l) {
        int i;
        this.f = true;
        mf0 mf0Var = this.h;
        mf0Var.setColorFilter(null);
        mf0Var.setImageDrawable(qy3.g(str));
        this.n.setText(charSequence);
        int i2 = this.a;
        if (ConnectionsManager.getInstance(i2).isTestBackend()) {
            i = 0;
            while (i < 4) {
                if (dlc.h(i).o() && !ConnectionsManager.getInstance(i).isTestBackend()) {
                    break;
                }
                i++;
            }
        }
        i = i2;
        if (l != null) {
            mf0Var.setAnimatedEmojiDrawable(new qm(9, i2, l.longValue()));
        } else if (!TextUtils.isEmpty(str)) {
            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
            tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
            py6.d0(i).m0(tL_inputStickerSetShortName, null, false, false, new y0(this, str, (byte) 0));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.xi));
        hashSet.add(Integer.valueOf(cyb.c6));
    }

    public final void b(boolean z, float f) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (!z && Math.abs(f - this.r) < 0.01f) {
            return;
        }
        this.r = f;
        int i = cyb.A6;
        yxb yxbVar = this.b;
        int u0 = cyb.u0(i, yxbVar);
        int i2 = cyb.xi;
        int f2 = hp2.f(f, u0, cyb.u0(i2, yxbVar));
        int f3 = hp2.f(f, cyb.u0(i, yxbVar), cyb.u0(i2, yxbVar));
        if (!this.f) {
            porterDuffColorFilter = new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN);
        } else {
            porterDuffColorFilter = null;
        }
        mf0 mf0Var = this.h;
        mf0Var.setColorFilter(porterDuffColorFilter);
        mf0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        mf0Var.invalidate();
        this.n.setTextColor(f3);
    }

    @Override
    public final void updateColors() {
        int u0;
        b(true, this.r);
        boolean z = this.d;
        yxb yxbVar = this.b;
        if (z) {
            u0 = cyb.p1(0.1f, cyb.u0(cyb.xi, yxbVar));
        } else {
            u0 = cyb.u0(cyb.c6, yxbVar);
        }
        int i = this.c;
        setBackground(cyb.V(u0, i, i));
    }
}
