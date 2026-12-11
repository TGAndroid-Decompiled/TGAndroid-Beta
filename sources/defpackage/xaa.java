package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class xaa {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public wba e;
    public final yaa f;

    public xaa(yaa yaaVar) {
        this.f = yaaVar;
        ImageReceiver imageReceiver = new ImageReceiver(yaaVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.A1 = true;
        imageReceiver.q0(am.M(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(am.M(13.0f));
    }

    public final void a(int i) {
        yaa yaaVar = this.f;
        ArrayList arrayList = yaaVar.F;
        if (i >= 0 && i < arrayList.size()) {
            this.e = (wba) arrayList.get(i);
            boolean z = yaaVar.w;
            ImageReceiver imageReceiver = this.a;
            if (z) {
                imageReceiver.I();
            }
            wba wbaVar = this.e;
            TL_stories.StoryItem storyItem = wbaVar.a;
            if (storyItem != null) {
                cfb.x(imageReceiver, storyItem);
            } else {
                leb lebVar = wbaVar.b;
                r65[] r65VarArr = cfb.a;
                if (lebVar.c.K) {
                    imageReceiver.Z(vs5.g(lebVar.f), "320_180", null, null, null, 0L, null, null, 0);
                } else {
                    imageReceiver.Z(vs5.g(lebVar.e), "320_180", null, null, null, 0L, null, null, 0);
                }
            }
            b();
        }
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_stories.StoryItem storyItem = this.e.a;
        if (storyItem != null) {
            yaa.a(spannableStringBuilder, storyItem.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        yaa yaaVar = this.f;
        int i = (int) (yaaVar.K + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = u8b.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, Integer.MAX_VALUE, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            yaa.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = u8b.c(spannableStringBuilder2, textPaint, (int) (yaaVar.K + 1.0f), alignment, 0.0f, null, Integer.MAX_VALUE, 2, true);
        }
    }
}
