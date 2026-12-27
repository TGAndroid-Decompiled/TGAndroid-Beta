package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class y8e implements zb6, yb6 {
    public final l9e a;
    public final TL_stories.StoryItem b;
    public final j9e c;

    public y8e(l9e l9eVar, TL_stories.StoryItem storyItem, j9e j9eVar) {
        this.a = l9eVar;
        this.b = storyItem;
        this.c = j9eVar;
    }

    @Override
    public final void a(String str) {
        an.h3(new nbb(this.a, this.b, str, this.c, (byte) 19));
    }

    @Override
    public final void n(Exception exc) {
        an.h3(new yob(this.a, this.b, this.c, (byte) 21));
    }
}
