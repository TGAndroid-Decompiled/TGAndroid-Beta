package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class y5a {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public x6a e;
    public final z5a f;

    public y5a(z5a z5aVar) {
        this.f = z5aVar;
        ImageReceiver imageReceiver = new ImageReceiver(z5aVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.A1 = true;
        imageReceiver.q0(hm.L(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(hm.L(13.0f));
    }

    public final void a(int i) {
        z5a z5aVar = this.f;
        ArrayList arrayList = z5aVar.F;
        if (i >= 0 && i < arrayList.size()) {
            this.e = (x6a) arrayList.get(i);
            boolean z = z5aVar.w;
            ImageReceiver imageReceiver = this.a;
            if (z) {
                imageReceiver.I();
            }
            x6a x6aVar = this.e;
            TL_stories.StoryItem storyItem = x6aVar.a;
            if (storyItem != null) {
                q9b.x(imageReceiver, storyItem);
            } else {
                y8b y8bVar = x6aVar.b;
                g35[] g35VarArr = q9b.a;
                if (y8bVar.c.K) {
                    imageReceiver.Z(ep5.g(y8bVar.f), "320_180", null, null, null, 0L, null, null, 0);
                } else {
                    imageReceiver.Z(ep5.g(y8bVar.e), "320_180", null, null, null, 0L, null, null, 0);
                }
            }
            b();
        }
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_stories.StoryItem storyItem = this.e.a;
        if (storyItem != null) {
            z5a.a(spannableStringBuilder, storyItem.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        z5a z5aVar = this.f;
        int i = (int) (z5aVar.K + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = i3b.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, Integer.MAX_VALUE, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            z5a.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = i3b.c(spannableStringBuilder2, textPaint, (int) (z5aVar.K + 1.0f), alignment, 0.0f, null, Integer.MAX_VALUE, 2, true);
        }
    }
}
