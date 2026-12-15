package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class yec implements u56, t56 {
    public final lfc a;
    public final TL_stories.StoryItem b;
    public final jfc c;

    public yec(lfc lfcVar, TL_stories.StoryItem storyItem, jfc jfcVar) {
        this.a = lfcVar;
        this.b = storyItem;
        this.c = jfcVar;
    }

    @Override
    public final void a(String str) {
        bm.f3(new d2b(this.a, this.b, str, this.c, (byte) 18));
    }

    @Override
    public final void k(Exception exc) {
        bm.f3(new jub(this.a, this.b, this.c, (byte) 10));
    }
}
