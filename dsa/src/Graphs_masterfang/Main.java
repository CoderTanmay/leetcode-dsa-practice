package Graphs_masterfang;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		bfs_dfs bfs = new bfs_dfs();
////		bfs.bfs();
//		bfs.dfsCaller();
		TimeNeededToInform prob = new TimeNeededToInform();
//		int[] manager = { 2, 2, -1, 2, 2, 2, 0 };
//		int[] informTime = { 2, 0, 1, 0, 0, 0, 0 };
//		prob.numOfMinutes(7, 2, manager, informTime);

//		int[] manager = { 2, 2, -1, 2, 2, 2 };
//		int[] informTime = { 0, 0, 1, 0, 0, 0 };
//		prob.numOfMinutes(6, 2, manager, informTime);

//		int[] manager = { 1, 2, 3, 4, 5, 6, -1 };
//		int[] informTime = { 0, 6, 5, 4, 3, 2, 1 };
//		prob.numOfMinutes(7, 6, manager, informTime);

//		int[] manager = { 5, 9, 6, 10, -1, 8, 9, 1, 9, 3, 4 };
//		int[] informTime = { 0, 213, 0, 253, 686, 170, 975, 0, 261, 309, 337 };
//		prob.numOfMinutes(11, 4, manager, informTime);

//		CourseSchedule schedule = new CourseSchedule();
//		int[][] prereqs = {{1,0},{2,1},{2,5},{0,3},{3,5},{4,5},{4,3}};
//		schedule.canFinish(6, prereqs);

//		int[][] prereqs = { { 1, 0 }, { 1, 2 }, { 0, 1 } };
//		schedule.canFinish(3, prereqs);
//		int[][] prereqs =  {{0,10},{3,18},{5,5},{6,11},{11,14},{13,1},{15,1},{17,4}};
//		schedule.canFinish(20, prereqs);
//		int[][] prereqs = { { 0, 1 } };
//		schedule.canFinish(2, prereqs);
		NetworkDelayTime prob2 = new NetworkDelayTime();
		int[][] times = {{2,1,1},{2,3,1},{3,4,1}};
		System.out.println(prob2.networkDelayTime(times, 4, 2));
	}

}
