public interface TaskCollection {
    TaskIterator createActiveIterator();
    TaskIterator createOverdueIterator();
}
