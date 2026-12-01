package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class y7a {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public x8a e;
    public final z7a f;

    public y7a(z7a z7aVar) {
        this.f = z7aVar;
        ImageReceiver imageReceiver = new ImageReceiver(z7aVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.A1 = true;
        imageReceiver.q0(gl.M(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(gl.M(13.0f));
    }

    public final void a(int i) {
        z7a z7aVar = this.f;
        ArrayList arrayList = z7aVar.F;
        if (i >= 0 && i < arrayList.size()) {
            this.e = (x8a) arrayList.get(i);
            boolean z = z7aVar.w;
            ImageReceiver imageReceiver = this.a;
            if (z) {
                imageReceiver.I();
            }
            x8a x8aVar = this.e;
            TL_stories.StoryItem storyItem = x8aVar.a;
            if (storyItem != null) {
                rbb.x(imageReceiver, storyItem);
            } else {
                zab zabVar = x8aVar.b;
                d45[] d45VarArr = rbb.a;
                if (zabVar.c.K) {
                    imageReceiver.Z(iq5.g(zabVar.f), "320_180", null, null, null, 0L, null, null, 0);
                } else {
                    imageReceiver.Z(iq5.g(zabVar.e), "320_180", null, null, null, 0L, null, null, 0);
                }
            }
            b();
        }
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_stories.StoryItem storyItem = this.e.a;
        if (storyItem != null) {
            z7a.a(spannableStringBuilder, storyItem.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        z7a z7aVar = this.f;
        int i = (int) (z7aVar.K + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = j5b.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, Integer.MAX_VALUE, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            z7a.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = j5b.c(spannableStringBuilder2, textPaint, (int) (z7aVar.K + 1.0f), alignment, 0.0f, null, Integer.MAX_VALUE, 2, true);
        }
    }
}
