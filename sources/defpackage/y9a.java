package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class y9a {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public yaa e;
    public final z9a f;

    public y9a(z9a z9aVar) {
        this.f = z9aVar;
        ImageReceiver imageReceiver = new ImageReceiver(z9aVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.A1 = true;
        imageReceiver.q0(pl.M(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(pl.M(13.0f));
    }

    public final void a(int i) {
        z9a z9aVar = this.f;
        ArrayList arrayList = z9aVar.F;
        if (i >= 0 && i < arrayList.size()) {
            this.e = (yaa) arrayList.get(i);
            boolean z = z9aVar.w;
            ImageReceiver imageReceiver = this.a;
            if (z) {
                imageReceiver.I();
            }
            yaa yaaVar = this.e;
            TL_stories.StoryItem storyItem = yaaVar.a;
            if (storyItem != null) {
                deb.x(imageReceiver, storyItem);
            } else {
                ldb ldbVar = yaaVar.b;
                h55[] h55VarArr = deb.a;
                if (ldbVar.c.K) {
                    imageReceiver.Z(lr5.g(ldbVar.f), "320_180", null, null, null, 0L, null, null, 0);
                } else {
                    imageReceiver.Z(lr5.g(ldbVar.e), "320_180", null, null, null, 0L, null, null, 0);
                }
            }
            b();
        }
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_stories.StoryItem storyItem = this.e.a;
        if (storyItem != null) {
            z9a.a(spannableStringBuilder, storyItem.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        z9a z9aVar = this.f;
        int i = (int) (z9aVar.K + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = u7b.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, Integer.MAX_VALUE, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            z9a.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = u7b.c(spannableStringBuilder2, textPaint, (int) (z9aVar.K + 1.0f), alignment, 0.0f, null, Integer.MAX_VALUE, 2, true);
        }
    }
}
