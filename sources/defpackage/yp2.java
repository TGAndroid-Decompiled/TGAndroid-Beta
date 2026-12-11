package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class yp2 extends FrameLayout implements bwb {
    public final ewb a;
    public final lf0 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;

    public yp2(Context context, ewb ewbVar) {
        super(context);
        this.a = ewbVar;
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        lf0Var.setRoundRadius(am.M(7.3125f));
        addView(lf0Var, b1f.d(26, 26.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, b1f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, b1f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        addView(linearLayout, b1f.d(-1, -2.0f, 19, 58.0f, 0.0f, 48.0f, 1.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131232199);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, b1f.d(24, 24.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        updateColors();
    }

    public final void a(int i, TLRPC.Chat chat) {
        int i2;
        if (chat == null) {
            return;
        }
        TLRPC.ChatFull N0 = li7.s1(i).N0(chat.id);
        setTitle(fi3.t(chat));
        if (N0 != null) {
            i2 = N0.linked_peers.size();
        } else {
            i2 = 0;
        }
        setSubtitle(jh6.G(i2, "CommunityWithChats", new Object[0]));
        this.b.g(chat, new zc0(chat));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.G6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        Drawable drawable = jwb.R0;
        lf0 lf0Var = this.b;
        kt3.a(canvas, drawable, (lf0Var.getWidth() / 2.0f) + lf0Var.getLeft(), (lf0Var.getHeight() / 2.0f) + lf0Var.getTop(), lf0Var.getHeight());
        super.dispatchDraw(canvas);
        ewb ewbVar = this.a;
        if (ewbVar != null) {
            paint = ewbVar.e("paintDivider");
        } else {
            paint = null;
        }
        if (paint == null) {
            paint = jwb.j0;
        }
        canvas.drawLine(am.M(58.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(56.0f), 1073741824));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        int i = jwb.z6;
        ewb ewbVar = this.a;
        this.e.setColorFilter(jwb.w0(i, ewbVar));
        this.c.setTextColor(jwb.w0(jwb.G6, ewbVar));
        this.d.setTextColor(jwb.w0(i, ewbVar));
    }
}
