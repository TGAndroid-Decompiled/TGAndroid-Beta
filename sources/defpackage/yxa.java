package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class yxa implements we, os7 {
    public final a1b a;
    public final TL_stories.StoryItem b;

    public yxa(a1b a1bVar, TL_stories.StoryItem storyItem) {
        this.a = a1bVar;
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
        a1b a1bVar = this.a;
        e eVar = a1bVar.k1;
        eVar.getMessagesController().S1().r(arrayList, a1bVar.c1);
        b61.b0(eVar).Q(2131624068, 36, uo6.G(1, "StoriesDeleted", new Object[0])).j();
        a1bVar.E(false);
    }
}
