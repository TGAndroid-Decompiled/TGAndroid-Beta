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
public final class z0 extends FrameLayout implements bwb {
    public final int a;
    public final ewb b;
    public int c;
    public boolean d;
    public TL_aicompose.AiComposeTone e;
    public boolean f;
    public final lf0 h;
    public final TextView n;
    public float r;

    public z0(int i, ewb ewbVar, Context context) {
        super(context);
        this.d = true;
        this.a = i;
        this.b = ewbVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        addView(linearLayout, b1f.d(-2, -2.0f, 17, 0.0f, 2.0f, 0.0f, 2.0f));
        lf0 lf0Var = new lf0(context);
        this.h = lf0Var;
        ru7.i(lf0Var);
        linearLayout.addView(lf0Var, b1f.t(24, 24, 49, 0, 4, 0, 0));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTypeface(am.o());
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        textView.setSingleLine();
        linearLayout.addView(textView, b1f.t(-2, -2, 49, 0, 2, 0, 0));
        n7f.b(this, 0.05f, 1.5f);
        b(true, 0.0f);
    }

    public final void a(String str, CharSequence charSequence, Long l) {
        int i;
        this.f = true;
        lf0 lf0Var = this.h;
        lf0Var.setColorFilter(null);
        lf0Var.setImageDrawable(ay3.g(str));
        this.n.setText(charSequence);
        int i2 = this.a;
        if (ConnectionsManager.getInstance(i2).isTestBackend()) {
            i = 0;
            while (i < 4) {
                if (djc.h(i).o() && !ConnectionsManager.getInstance(i).isTestBackend()) {
                    break;
                }
                i++;
            }
        }
        i = i2;
        if (l != null) {
            lf0Var.setAnimatedEmojiDrawable(new pm(9, i2, l.longValue()));
        } else if (!TextUtils.isEmpty(str)) {
            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
            tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
            rx6.d0(i).m0(tL_inputStickerSetShortName, null, false, false, new y0(this, str, (byte) 0));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.Di));
        hashSet.add(Integer.valueOf(jwb.i6));
    }

    public final void b(boolean z, float f) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (!z && Math.abs(f - this.r) < 0.01f) {
            return;
        }
        this.r = f;
        int i = jwb.G6;
        ewb ewbVar = this.b;
        int w0 = jwb.w0(i, ewbVar);
        int i2 = jwb.Di;
        int f2 = vo2.f(f, w0, jwb.w0(i2, ewbVar));
        int f3 = vo2.f(f, jwb.w0(i, ewbVar), jwb.w0(i2, ewbVar));
        if (!this.f) {
            porterDuffColorFilter = new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN);
        } else {
            porterDuffColorFilter = null;
        }
        lf0 lf0Var = this.h;
        lf0Var.setColorFilter(porterDuffColorFilter);
        lf0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        lf0Var.invalidate();
        this.n.setTextColor(f3);
    }

    @Override
    public final void updateColors() {
        int w0;
        b(true, this.r);
        boolean z = this.d;
        ewb ewbVar = this.b;
        if (z) {
            w0 = jwb.r1(0.1f, jwb.w0(jwb.Di, ewbVar));
        } else {
            w0 = jwb.w0(jwb.i6, ewbVar);
        }
        int i = this.c;
        setBackground(jwb.Y(w0, i, i));
    }
}
