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
public final class y0 extends FrameLayout implements c6c {
    public final int a;
    public final f6c b;
    public int c;
    public boolean d;
    public TL_aicompose.AiComposeTone e;
    public boolean f;
    public final xf0 h;
    public final TextView n;
    public float r;

    public y0(int i, f6c f6cVar, Context context) {
        super(context);
        this.d = true;
        this.a = i;
        this.b = f6cVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        addView(linearLayout, zdf.d(-2, -2.0f, 17, 0.0f, 2.0f, 0.0f, 2.0f));
        xf0 xf0Var = new xf0(context);
        this.h = xf0Var;
        v18.i(xf0Var);
        linearLayout.addView(xf0Var, zdf.t(24, 24, 49, 0, 4, 0, 0));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTypeface(cm.o());
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        textView.setSingleLine();
        linearLayout.addView(textView, zdf.t(-2, -2, 49, 0, 2, 0, 0));
        nkf.b(this, 0.05f, 1.5f);
        b(true, 0.0f);
    }

    public final void a(String str, CharSequence charSequence, Long l) {
        int i;
        this.f = true;
        xf0 xf0Var = this.h;
        xf0Var.setColorFilter(null);
        xf0Var.setImageDrawable(m14.g(str));
        this.n.setText(charSequence);
        int i2 = this.a;
        if (ConnectionsManager.getInstance(i2).isTestBackend()) {
            i = 0;
            while (i < 4) {
                if (ztc.h(i).o() && !ConnectionsManager.getInstance(i).isTestBackend()) {
                    break;
                }
                i++;
            }
        }
        i = i2;
        if (l != null) {
            xf0Var.setAnimatedEmojiDrawable(new rm(9, i2, l.longValue()));
        } else if (!TextUtils.isEmpty(str)) {
            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
            tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
            l47.d0(i).m0(tL_inputStickerSetShortName, null, false, false, new x0(this, str, (byte) 0));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.xi));
        hashSet.add(Integer.valueOf(j6c.c6));
    }

    public final void b(boolean z, float f) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (!z && Math.abs(f - this.r) < 0.01f) {
            return;
        }
        this.r = f;
        int i = j6c.A6;
        f6c f6cVar = this.b;
        int u0 = j6c.u0(i, f6cVar);
        int i2 = j6c.xi;
        int f2 = lq2.f(f, u0, j6c.u0(i2, f6cVar));
        int f3 = lq2.f(f, j6c.u0(i, f6cVar), j6c.u0(i2, f6cVar));
        if (!this.f) {
            porterDuffColorFilter = new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN);
        } else {
            porterDuffColorFilter = null;
        }
        xf0 xf0Var = this.h;
        xf0Var.setColorFilter(porterDuffColorFilter);
        xf0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        xf0Var.invalidate();
        this.n.setTextColor(f3);
    }

    @Override
    public final void updateColors() {
        int u0;
        b(true, this.r);
        boolean z = this.d;
        f6c f6cVar = this.b;
        if (z) {
            u0 = j6c.p1(0.1f, j6c.u0(j6c.xi, f6cVar));
        } else {
            u0 = j6c.u0(j6c.c6, f6cVar);
        }
        int i = this.c;
        setBackground(j6c.V(u0, i, i));
    }
}
