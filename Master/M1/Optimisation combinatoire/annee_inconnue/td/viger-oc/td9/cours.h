#ifndef __COURS_H
#define __COURS_H

#include <vector>

using std::vector;

// On vous donne une liste de cours ayant chacun une capacité d'étudiants
// donnée (`course_capacities`), et une liste d'étudiants avec leurs souhaits:
// - les cours potentiels auquels ils aimeraient assister (`potential_courses`)
// - le nombre total de cours auquels ils aimeraient assister (`num_courses`).
// Note: on peut avoir num_courses < potential_courses.size(): un étudiant peut
//       dire "je veux suivre 5 cours, n'importe lesquels"
//
// Il faut determiner, pour chaque étudiant, quels cours il suivra: ils
// doivent faire partie de ses voeux, et ne pas depasser le nombre voulu.
// De plus, pour chaque cours, le nombre total d'étudiants assignés devra
// rester inférieur ou égal à la capacité du cours.
// 
// L'objectif est de maximiser la somme totale du nombre d'étudiants dans
// chaque cours.
// 
// Cette fonction doit renvoyer une liste de taille students.size() dont
// l'élément #s est la liste des cours suivi par l'étudiant s dans la solution
// optimale.
struct StudentWish {
  int num_courses;
  vector<int> potential_courses;
};
vector<vector<int>> CourseAssignment(const vector<StudentWish>& students,
                                     const vector<int>& course_capacities);

#endif  // __COURS_H
