package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class zpa implements re, an7 {
    public final nsa a;
    public final TL_stories.StoryItem b;

    public zpa(nsa nsaVar, TL_stories.StoryItem storyItem) {
        this.a = nsaVar;
        this.b = storyItem;
    }

    @Override
    public final void a(String str) {
        this.a.F0(this.b, str);
    }

    @Override
    public final void u(ze zeVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        nsa nsaVar = this.a;
        e eVar = nsaVar.k1;
        eVar.getMessagesController().S1().r(arrayList, nsaVar.c1);
        v41.b0(eVar).Q(2131624068, 36, fj6.G(1, "StoriesDeleted", new Object[0])).j();
        nsaVar.E(false);
    }
}
