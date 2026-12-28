package defpackage;
public final class x9b {
    public zjc a;
    public xa7 b;

    public final int a() {
        zjc zjcVar = this.a;
        if (zjcVar instanceof akc) {
            return ((akc) zjcVar).forwards;
        }
        if (zjcVar instanceof bkc) {
            return ((bkc) zjcVar).forwards;
        }
        return 0;
    }

    public final int b() {
        zjc zjcVar = this.a;
        if (zjcVar instanceof akc) {
            return ((akc) zjcVar).msg_id;
        }
        if (zjcVar instanceof bkc) {
            return ((bkc) zjcVar).story_id;
        }
        return 0;
    }

    public final int c() {
        zjc zjcVar = this.a;
        if (zjcVar instanceof akc) {
            return ((akc) zjcVar).reactions;
        }
        if (zjcVar instanceof bkc) {
            return ((bkc) zjcVar).reactions;
        }
        return 0;
    }

    public final int d() {
        zjc zjcVar = this.a;
        if (zjcVar instanceof akc) {
            return ((akc) zjcVar).views;
        }
        if (zjcVar instanceof bkc) {
            return ((bkc) zjcVar).views;
        }
        return 0;
    }
}
