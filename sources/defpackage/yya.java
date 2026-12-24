package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class yya implements we, ct7 {
    public final a2b a;
    public final TL_stories.StoryItem b;

    public yya(a2b a2bVar, TL_stories.StoryItem storyItem) {
        this.a = a2bVar;
        this.b = storyItem;
    }

    @Override
    public final void a(String str) {
        this.a.E0(this.b, str);
    }

    @Override
    public final void y(ef efVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        a2b a2bVar = this.a;
        e eVar = a2bVar.k1;
        eVar.getMessagesController().R1().r(arrayList, a2bVar.c1);
        d61.b0(eVar).Q(2131624068, 36, xo6.G(1, "StoriesDeleted", new Object[0])).j();
        a2bVar.E(false);
    }
}
