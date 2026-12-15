package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class wec implements s56, r56 {
    public final jfc a;
    public final TL_stories.StoryItem b;
    public final hfc c;

    public wec(jfc jfcVar, TL_stories.StoryItem storyItem, hfc hfcVar) {
        this.a = jfcVar;
        this.b = storyItem;
        this.c = hfcVar;
    }

    @Override
    public final void a(String str) {
        bm.f3(new b2b(this.a, this.b, str, this.c, (byte) 18));
    }

    @Override
    public final void k(Exception exc) {
        bm.f3(new hub(this.a, this.b, this.c, (byte) 10));
    }
}
