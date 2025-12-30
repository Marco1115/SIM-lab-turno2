package a06.e1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class ZipCombinerFactoryImpl implements ZipCombinerFactory {

    @Override
    public <X, Y> ZipCombiner<X, Y, Pair<X, Y>> classical() {
        return new ZipCombiner<X,Y,Pair<X,Y>>() {

            @Override
            public List<Pair<X, Y>> zipCombine(List<X> l1, List<Y> l2) {
                List<Pair<X, Y>> resultList = new ArrayList<>();
                for (int i = 0; i < l1.size(); i++) {
                    resultList.add(new Pair<X,Y>(l1.get(i), l2.get(i)));
                }
                return resultList;
            }
            
        };
    }

    @Override
    public <X, Y, Z> ZipCombiner<X, Y, Z> mapFilter(Predicate<X> predicate, Function<Y, Z> mapper) {
        return new ZipCombiner<X,Y,Z>() {

            final ZipCombiner<X, Y, Pair<X, Y>> basicCombiner = classical();

            @Override
            public List<Z> zipCombine(List<X> l1, List<Y> l2) {
                List<Z> resultList = new ArrayList<>();
                List<Pair<X, Y>> pairsList = basicCombiner.zipCombine(l1, l2);
                for (Pair<X, Y> pair: pairsList) {
                    if (predicate.test(pair.get1())) {
                        resultList.add(mapper.apply(pair.get2()));
                    }
                }
                return resultList;
            }
            
        };
    }

    @Override
    public <Y> ZipCombiner<Integer, Y, List<Y>> taker() {
        return new ZipCombiner<Integer,Y,List<Y>>() {

            @Override
            public List<List<Y>> zipCombine(List<Integer> l1, List<Y> l2) {
                List<List<Y>> resultList = new ArrayList<>();
                Iterator<Y> l2Iterator = l2.iterator();
                for (int length: l1) {
                    List<Y> innerList = new ArrayList<>();
                    for (int i = 0; i < length; i++) {
                        innerList.add(l2Iterator.next());
                    }
                    resultList.add(innerList);
                }
                return resultList;
            }
            
        };
    }

    @Override
    public <X> ZipCombiner<X, Integer, Pair<X, Integer>> countUntilZero() {
        return new ZipCombiner<X,Integer,Pair<X,Integer>>() {

            @Override
            public List<Pair<X, Integer>> zipCombine(List<X> l1, List<Integer> l2) {
                List<Pair<X, Integer>> resultList = new ArrayList<>();
                Iterator<Integer> l2Iterator = l2.iterator();
                for (X elem: l1) {
                    int counter = 0;
                    while (l2Iterator.next() != 0) {
                        counter++;
                    }
                    resultList.add(new Pair<X,Integer>(elem, counter));
                }
                return resultList;
            }
            
        };
    }
}
