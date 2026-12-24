package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xs5 extends e {
    public h9a a;
    public int b;

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.U6));
        hashSet.add(Integer.valueOf(p0c.X5));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.D6));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(wi6.M0(2131751088, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 29));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u1 u1Var = new u1(context, (byte) 9);
        u1Var.setOrientation(1);
        h9a h9aVar = new h9a(context, u1Var, this.resourceProvider, false);
        this.a = h9aVar;
        h9aVar.setFillViewport(true);
        this.a.setVerticalScrollBarEnabled(false);
        r1c.h(p0c.U6, this.resourceProvider, this.a);
        this.a.addView(u1Var, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.addView(this.a, o6f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setTag(-33024);
        frameLayout2.setPadding(0, bm.M(8.0f), 0, bm.M(12.0f));
        u1Var.addView(frameLayout2, o6f.o(-1, -2));
        y73 y73Var = new y73(this, context, frameLayout2, (byte) 1);
        y73Var.setScaleType(ImageView.ScaleType.FIT_XY);
        this.a.addOnLayoutChangeListener(new yl1(y73Var, (byte) 5));
        frameLayout2.addView(y73Var, o6f.e(-1, -2, 1));
        TextView textView = new TextView(context);
        r1c.h(p0c.X5, this.resourceProvider, textView);
        r1c.X(textView, p0c.A6, this.resourceProvider);
        textView.setGravity(17);
        textView.setTypeface(Typeface.MONOSPACE);
        textView.setTextSize(1, 16.0f);
        textView.setLineSpacing(bm.M(2.0f), 1.0f);
        textView.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        u1Var.addView(textView, o6f.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTag(-33024);
        r1c.X(textView2, p0c.v6, this.resourceProvider);
        r1c.G(textView2, p0c.D6, this.resourceProvider);
        textView2.setTextSize(1, 14.0f);
        textView2.setLinksClickable(true);
        textView2.setClickable(true);
        textView2.setGravity(17);
        textView2.setMovementMethod(new xl((byte) 2));
        textView2.setPadding(bm.M(16.0f), bm.M(12.0f), bm.M(16.0f), bm.M(12.0f));
        u1Var.addView(textView2, o6f.o(-1, -2));
        TLRPC.EncryptedChat a1 = pk7.u1(this.currentAccount).a1(Integer.valueOf(this.b));
        if (a1 != null) {
            ys5 ys5Var = new ys5();
            y73Var.setImageDrawable(ys5Var);
            byte[] bArr = a1.key_hash;
            ys5Var.a = bArr;
            if (bArr == null) {
                byte[] bArr2 = new byte[16];
                System.arraycopy(Utilities.n(a1.auth_key), 0, bArr2, 0, 16);
                ys5Var.a = bArr2;
                a1.key_hash = bArr2;
            }
            ys5Var.invalidateSelf();
            TLRPC.User Z1 = pk7.u1(this.currentAccount).Z1(Long.valueOf(a1.user_id));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            byte[] bArr3 = a1.key_hash;
            if (bArr3.length > 16) {
                String f = Utilities.f(bArr3);
                for (int i = 0; i < 32; i++) {
                    if (i != 0) {
                        if (i % 8 == 0) {
                            spannableStringBuilder.append('\n');
                        } else if (i % 4 == 0) {
                            spannableStringBuilder.append(' ');
                        }
                    }
                    int i2 = i << 1;
                    spannableStringBuilder.append((CharSequence) f.substring(i2, i2 + 2));
                    if (i % 8 != 7) {
                        spannableStringBuilder.append(' ');
                    }
                }
            }
            textView.setText(spannableStringBuilder.toString());
            spannableStringBuilder.clear();
            String str = Z1.first_name;
            spannableStringBuilder.append((CharSequence) bm.W2(wi6.a0("EncryptionKeyDescription", null, 2131751087, str, str)));
            int indexOf = spannableStringBuilder.toString().indexOf("telegram.org");
            if (indexOf != -1) {
                spannableStringBuilder.setSpan(new elc(wi6.M0(2131751086, null), null), indexOf, indexOf + 12, 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        return this.fragmentView;
    }

    @Override
    public final h9a getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.b = getArguments().getInt("chat_id");
        return super.onFragmentCreate();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
