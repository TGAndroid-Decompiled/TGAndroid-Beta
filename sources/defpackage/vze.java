package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class vze implements b66, a66 {
    public final i0f a;
    public final TL_stories.StoryItem b;
    public final g0f c;

    public vze(i0f i0fVar, TL_stories.StoryItem storyItem, g0f g0fVar) {
        this.a = i0fVar;
        this.b = storyItem;
        this.c = g0fVar;
    }

    @Override
    public final void a(String str) {
        nm.h3(new k0b(this.a, this.b, str, this.c, (byte) 19));
    }

    @Override
    public final void o(Exception exc) {
        nm.h3(new pdb(this.a, this.b, this.c, (byte) 20));
    }
}
